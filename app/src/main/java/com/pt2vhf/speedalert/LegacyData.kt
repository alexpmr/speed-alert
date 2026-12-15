package com.pt2vhf.speedalert

import android.content.Context
import java.io.File

/**
 * Removes data left by features dropped in 1.0.10: the opt-in install statistics
 * (preference and pseudonymous UUID) and the stored error reports ("Marcar erro").
 * Safe to run on every start; it only deletes what is still there.
 */
object LegacyData {
  val obsoletePrefs=setOf("shareStats","installUuid")
  val obsoleteFiles=listOf("reports.json","reports.json.tmp")

  fun staleKeys(present:Set<String>)=present intersect obsoletePrefs

  fun clean(context:Context) {
    try {
      val p=AppConfig.prefs(context)
      val stale=staleKeys(p.all.keys)
      if(stale.isNotEmpty()) p.edit().apply { stale.forEach { remove(it) } }.apply()
      val dir=context.applicationContext.filesDir
      obsoleteFiles.forEach { File(dir,it).delete() }
    } catch(_:Exception) {
      // Leftovers are harmless; never block startup because of them.
    }
  }
}
