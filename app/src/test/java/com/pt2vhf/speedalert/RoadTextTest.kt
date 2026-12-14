package com.pt2vhf.speedalert

import org.junit.Assert.*
import org.junit.Test

/** Line under the road name: a found road shows no data source (OSM, bloco); statuses stay. */
class RoadTextTest {
  private fun best(name:String)=RoadMatcher.Pick.Best(RoadMatcher.Candidate(3.0,60.0,name,42))

  @Test fun foundRoadShowsNoDataSource() {
    val r=RoadText.result(best("Eixo Monumental"))
    assertEquals("",r.source)
    assertEquals(60.0,r.limit!!,0.0)
    assertEquals("Eixo Monumental",r.roadName)
    assertEquals(42L,r.wayId)
  }
  @Test fun foundRoadWithoutNameKeepsPlaceholder() {
    assertEquals("Via não identificada",RoadText.result(best("")).roadName)
  }
  @Test fun statusesStayOnScreen() {
    assertEquals("VIA OU LIMITE NÃO CADASTRADO",RoadText.result(RoadMatcher.Pick.None).source)
    assertEquals("VIA AMBÍGUA",RoadText.result(RoadMatcher.Pick.Ambiguous).source)
    assertNull(RoadText.result(RoadMatcher.Pick.Ambiguous).limit)
  }
  @Test fun manualLimitLabel() {
    assertEquals("",RoadText.withManual(false,""))
    assertEquals("VIA AMBÍGUA",RoadText.withManual(false,"VIA AMBÍGUA"))
    assertEquals("MANUAL",RoadText.withManual(true,""))
    assertEquals("MANUAL • VIA AMBÍGUA",RoadText.withManual(true,"VIA AMBÍGUA"))
  }
}
