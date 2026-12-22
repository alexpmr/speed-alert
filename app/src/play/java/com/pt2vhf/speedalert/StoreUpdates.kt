package com.pt2vhf.speedalert

import android.app.Activity
import android.app.AlertDialog
import android.util.Log
import java.lang.ref.WeakReference
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability

/**
 * Google Play in-app updates. When the app is opened, before monitoring starts, Play's own
 * full-screen update runs (immediate) and reopens the app. With monitoring already running,
 * Play downloads in the background (flexible) and the restart is offered only while the
 * vehicle is stopped. The rules are in [UpdatePolicy].
 */
object StoreUpdates {
  private const val REQUEST=7301
  private var manager:AppUpdateManager?=null
  private var listener:InstallStateUpdatedListener?=null
  private var restartDialog:AlertDialog?=null
  private var current=WeakReference<Activity>(null)
  /** The immediate flow installs by itself: no restart prompt on top of it. */
  private var immediate=false

  private fun stopped():Boolean {
    val speed=MonitorService.latest?.speed ?: -1.0
    return speed<5.0   // unknown speed (-1) also counts as stopped
  }

  fun onResume(activity:Activity,opening:Boolean) {
    val app=activity.applicationContext
    current=WeakReference(activity)
    val m=manager ?: AppUpdateManagerFactory.create(app).also { manager=it }
    if(listener==null) {
      listener=InstallStateUpdatedListener { state ->
        if(state.installStatus()==InstallStatus.DOWNLOADED && !immediate)
          current.get()?.let { offerRestart(it,m) }
      }.also { m.registerListener(it) }
    }
    m.appUpdateInfo.addOnSuccessListener { info ->
      if(activity.isFinishing || activity.isDestroyed) return@addOnSuccessListener
      val prefs=AppConfig.prefs(app)
      val key="storeUpdatePrompt_"+info.availableVersionCode()
      val now=System.currentTimeMillis()
      val action=UpdatePolicy.decide(UpdatePolicy.State(
        opening=opening,
        monitoring=MonitorService.latest!=null,
        stopped=stopped(),
        available=info.updateAvailability()==UpdateAvailability.UPDATE_AVAILABLE,
        downloaded=info.installStatus()==InstallStatus.DOWNLOADED,
        inProgress=info.updateAvailability()==UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS,
        immediateAllowed=info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE),
        flexibleAllowed=info.isUpdateTypeAllowed(AppUpdateType.FLEXIBLE),
        sincePromptMs=now-prefs.getLong(key,0L)))
      when(action) {
        UpdatePolicy.Action.NONE -> {}
        UpdatePolicy.Action.INSTALL_DOWNLOADED -> m.completeUpdate()
        UpdatePolicy.Action.ASK_RESTART -> offerRestart(activity,m)
        UpdatePolicy.Action.UPDATE_NOW,UpdatePolicy.Action.UPDATE_IN_BACKGROUND -> {
          prefs.edit().putLong(key,now).apply()
          immediate=action==UpdatePolicy.Action.UPDATE_NOW
          try {
            m.startUpdateFlowForResult(info,activity,AppUpdateOptions.newBuilder(
              if(immediate) AppUpdateType.IMMEDIATE else AppUpdateType.FLEXIBLE).build(),REQUEST)
          } catch(e:Exception) { Log.w("PT2VHF.Update","Play update flow failed",e) }
        }
      }
    }.addOnFailureListener { Log.d("PT2VHF.Update","Play update check unavailable",it) }
  }

  private fun offerRestart(activity:Activity,m:AppUpdateManager) {
    if(activity.isFinishing || activity.isDestroyed || restartDialog?.isShowing==true) return
    if(!stopped()) return   // asked again on the next resume, never while driving
    restartDialog=AlertDialog.Builder(activity)
      .setTitle("Atualização pronta")
      .setMessage("A nova versão foi baixada pelo Google Play. Reiniciar o app agora para concluir? "+
        "O monitoramento será retomado após o aviso inicial.")
      .setNegativeButton("Depois",null)
      .setPositiveButton("Reiniciar") { _,_ -> m.completeUpdate() }
      .show()
  }
}
