package com.pt2vhf.speedalert

import org.junit.Assert.*
import org.junit.Test

class LegacyDataTest {
  @Test fun statisticsPreferencesAreObsolete() {
    assertEquals(setOf("shareStats","installUuid"),LegacyData.obsoletePrefs)
  }
  @Test fun onlyObsoleteKeysPresentAreRemoved() {
    val present=setOf("shareStats","installUuid","volume","showCoords","statsNoticeAccepted")
    assertEquals(setOf("shareStats","installUuid"),LegacyData.staleKeys(present))
  }
  @Test fun nothingToRemoveOnFreshInstall() {
    assertTrue(LegacyData.staleKeys(setOf("volume")).isEmpty())
  }
  @Test fun errorReportsFileIsObsolete() {
    assertEquals(listOf("reports.json","reports.json.tmp"),LegacyData.obsoleteFiles)
  }
  @Test fun settingsBackupNoLongerCarriesStatistics() {
    assertFalse("shareStats" in SettingsBackup.booleanKeys)
    assertTrue("showCoords" in SettingsBackup.booleanKeys)
  }
}
