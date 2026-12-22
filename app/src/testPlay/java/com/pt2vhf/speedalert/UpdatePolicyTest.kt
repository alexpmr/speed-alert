package com.pt2vhf.speedalert

import com.pt2vhf.speedalert.UpdatePolicy.Action.*
import org.junit.Assert.assertEquals
import org.junit.Test

class UpdatePolicyTest {
  private val day=24L*60*60*1000
  /** App just opened, monitoring not started, new version on Play. */
  private val opened=UpdatePolicy.State(opening=true,monitoring=false,stopped=true,available=true)
  /** Back to the screen with monitoring running. */
  private val driving=opened.copy(opening=false,monitoring=true,stopped=false)

  @Test fun openingWithNewVersionUpdatesRightAway() =
    assertEquals(UPDATE_NOW,UpdatePolicy.decide(opened))
  @Test fun openingAsksAgainEvenIfAskedToday() =
    assertEquals(UPDATE_NOW,UpdatePolicy.decide(opened.copy(sincePromptMs=0)))
  @Test fun openingWithoutNewVersionDoesNothing() =
    assertEquals(NONE,UpdatePolicy.decide(opened.copy(available=false)))
  @Test fun openingInstallsVersionAlreadyDownloaded() =
    assertEquals(INSTALL_DOWNLOADED,UpdatePolicy.decide(opened.copy(downloaded=true)))
  @Test fun openingFallsBackToBackgroundWhenImmediateIsNotAllowed() =
    assertEquals(UPDATE_IN_BACKGROUND,UpdatePolicy.decide(opened.copy(immediateAllowed=false)))

  @Test fun neverTakesOverTheScreenWhileMonitoring() {
    val s=opened.copy(monitoring=true)
    assertEquals(UPDATE_IN_BACKGROUND,UpdatePolicy.decide(s))
    assertEquals(ASK_RESTART,UpdatePolicy.decide(s.copy(downloaded=true)))
    assertEquals(NONE,UpdatePolicy.decide(s.copy(inProgress=true)))
  }
  @Test fun refusingOnOpeningIsNotFollowedByAnotherPrompt() =
    assertEquals(NONE,UpdatePolicy.decide(opened.copy(opening=false,sincePromptMs=0)))
  @Test fun returningToTheAppOffersBackgroundDownloadOncePerDay() {
    assertEquals(NONE,UpdatePolicy.decide(driving.copy(sincePromptMs=day-1)))
    assertEquals(UPDATE_IN_BACKGROUND,UpdatePolicy.decide(driving.copy(sincePromptMs=day)))
  }
  @Test fun restartIsOfferedOnlyWhenStopped() {
    val done=driving.copy(downloaded=true)
    assertEquals(NONE,UpdatePolicy.decide(done))
    assertEquals(ASK_RESTART,UpdatePolicy.decide(done.copy(stopped=true)))
  }
  @Test fun interruptedUpdateIsResumedOnlyOnTheNextOpening() {
    val s=opened.copy(available=false,inProgress=true)
    assertEquals(UPDATE_NOW,UpdatePolicy.decide(s))
    assertEquals(NONE,UpdatePolicy.decide(s.copy(opening=false)))
  }
}
