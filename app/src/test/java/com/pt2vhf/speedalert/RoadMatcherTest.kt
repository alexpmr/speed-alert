package com.pt2vhf.speedalert

import org.junit.Assert.*
import org.junit.Test

class RoadMatcherTest {
  // Brasília, near the Esplanada. 0.0001° of latitude ≈ 11 m.
  private val lat=-15.7940
  private val lon=-47.8820
  private fun eastMeters(m:Double)=m/(111320.0*Math.cos(Math.toRadians(lat)))

  /** North-south segment 10 m east of the driver. */
  private fun northSouth(offsetM:Double=10.0,bearing:Double)=RoadMatcher.hit(
    lat,lon,bearing,lat-0.001,lon+eastMeters(offsetM),lat+0.001,lon+eastMeters(offsetM))

  @Test fun drivingAlongTheSegmentUsesForwardLimit() {
    val h=northSouth(bearing=0.0)!!
    assertEquals(10.0,h.distance,0.5)
    assertEquals(0.0,h.heading,0.5)
    assertTrue(h.forward)
  }
  @Test fun drivingAgainstTheSegmentUsesBackwardLimit() {
    val h=northSouth(bearing=180.0)!!
    assertFalse(h.forward)
    assertEquals(0.0,h.heading,0.5)
  }
  @Test fun ignoresRoadsTooFarAway() {
    assertNull(northSouth(offsetM=30.0,bearing=0.0))
  }
  @Test fun ignoresCrossingRoads() {
    assertNull(northSouth(bearing=90.0))
  }
  @Test fun ignoresDegenerateSegments() {
    assertNull(RoadMatcher.hit(lat,lon,0.0,lat,lon,lat,lon))
  }
  @Test fun scoreWeighsDistanceAndHeading() {
    val h=northSouth(bearing=20.0)!!
    assertEquals(h.distance+h.heading*0.3,h.score,1e-9)
  }

  private fun c(score:Double,speed:Double?,name:String,way:Long)=
    RoadMatcher.Candidate(score,speed,name,way)

  @Test fun noCandidatesMeansNoRoad() {
    assertEquals(RoadMatcher.Pick.None,RoadMatcher.pick(emptyList()))
  }
  @Test fun picksTheClosestCandidate() {
    val best=c(3.0,60.0,"Eixo Monumental",1)
    val pick=RoadMatcher.pick(listOf(c(20.0,40.0,"Via S1",2),best))
    assertEquals(RoadMatcher.Pick.Best(best),pick)
  }
  @Test fun nearbyRoadWithOtherLimitIsAmbiguous() {
    val pick=RoadMatcher.pick(listOf(c(3.0,60.0,"Eixo Monumental",1),c(6.0,40.0,"Via S1",2)))
    assertEquals(RoadMatcher.Pick.Ambiguous,pick)
  }
  @Test fun nearbyRoadWithOtherNameIsAmbiguous() {
    val pick=RoadMatcher.pick(listOf(c(3.0,60.0,"Eixo Monumental",1),c(6.0,60.0,"Via S1",2)))
    assertEquals(RoadMatcher.Pick.Ambiguous,pick)
  }
  @Test fun splitWayWithSameLimitAndNameIsNotAmbiguous() {
    val best=c(3.0,60.0,"Eixo Monumental",1)
    assertEquals(RoadMatcher.Pick.Best(best),RoadMatcher.pick(listOf(best,c(6.0,60.0,"Eixo Monumental",2))))
  }
  @Test fun sameWayTwiceIsNotAmbiguous() {
    val best=c(3.0,60.0,"Eixo Monumental",1)
    assertEquals(RoadMatcher.Pick.Best(best),RoadMatcher.pick(listOf(best,c(5.0,40.0,"Eixo Monumental",1))))
  }
  @Test fun distantCompetitorIsNotAmbiguous() {
    val best=c(3.0,60.0,"Eixo Monumental",1)
    assertEquals(RoadMatcher.Pick.Best(best),RoadMatcher.pick(listOf(best,c(10.5,40.0,"Via S1",2))))
  }
}
