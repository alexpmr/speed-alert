package com.pt2vhf.speedalert

/** What to do about a Google Play update. No Play or Android classes, so it is unit-tested. */
object UpdatePolicy {
  const val PROMPT_INTERVAL_MS=24L*60*60*1000
  enum class Action { NONE, UPDATE_NOW, UPDATE_IN_BACKGROUND, INSTALL_DOWNLOADED, ASK_RESTART }
  data class State(
    /** The app was just opened (not a return to the screen or a rotation). */
    val opening:Boolean,
    val monitoring:Boolean,
    val stopped:Boolean,
    val available:Boolean,
    val downloaded:Boolean=false,
    val inProgress:Boolean=false,
    val immediateAllowed:Boolean=true,
    val flexibleAllowed:Boolean=true,
    val sincePromptMs:Long=Long.MAX_VALUE
  )
  fun decide(s:State):Action {
    // Play takes over the screen and restarts the app: only before monitoring starts.
    val canTakeOver=s.opening && !s.monitoring
    return when {
      s.downloaded -> if(canTakeOver) Action.INSTALL_DOWNLOADED
        else if(s.stopped) Action.ASK_RESTART else Action.NONE
      // Resumed only on opening: doing it on every return would trap whoever cancels.
      s.inProgress -> if(canTakeOver) Action.UPDATE_NOW else Action.NONE
      !s.available -> Action.NONE
      canTakeOver && s.immediateAllowed -> Action.UPDATE_NOW
      s.flexibleAllowed && s.sincePromptMs>=PROMPT_INTERVAL_MS -> Action.UPDATE_IN_BACKGROUND
      else -> Action.NONE
    }
  }
}
