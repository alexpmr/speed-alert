package com.pt2vhf.speedalert

import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.min

/**
 * Pure road-matching rules used by [Roads.resolve], kept free of Android and SQLite so they
 * can be unit tested: how close a segment must be, how well it must line up with the GPS
 * heading, and when two nearby roads make the limit ambiguous.
 */
object RoadMatcher {
  const val MAX_DISTANCE_M=27.0
  const val MAX_HEADING_DEG=45.0
  const val AMBIGUITY_MARGIN=7.0

  /** [forward] true means the driver goes from point 1 to point 2 (use the `fwd` limit). */
  data class Hit(val distance:Double,val heading:Double,val forward:Boolean) {
    val score get()=distance+heading*0.3
  }

  fun hit(lat:Double,lon:Double,bearing:Double,
          lat1:Double,lon1:Double,lat2:Double,lon2:Double):Hit? {
    val factor=111320.0*cos(Math.toRadians(lat))
    val x1=(lon1-lon)*factor
    val y1=(lat1-lat)*111320.0
    val x2=(lon2-lon)*factor
    val y2=(lat2-lat)*111320.0
    val dx=x2-x1;val dy=y2-y1
    val n=dx*dx+dy*dy
    if(n<1.0)return null
    val t=(-(x1*dx+y1*dy)/n).coerceIn(0.0,1.0)
    val distance=hypot(x1+t*dx,y1+t*dy)
    if(distance>MAX_DISTANCE_M)return null
    val segmentBearing=(Math.toDegrees(atan2(dx,dy))+360.0)%360.0
    val f=angle(bearing,segmentBearing)
    val b=angle(bearing,(segmentBearing+180)%360)
    val heading=min(f,b)
    if(heading>MAX_HEADING_DEG)return null
    return Hit(distance,heading,f<=b)
  }

  /** [source] is an index the caller uses to find which database the road came from. */
  data class Candidate(val score:Double,val speed:Double?,val name:String,val wayid:Long,val source:Int=0)

  sealed class Pick {
    object None:Pick()
    object Ambiguous:Pick()
    data class Best(val candidate:Candidate):Pick()
  }

  fun pick(candidates:List<Candidate>):Pick {
    val sorted=candidates.sortedBy {it.score}
    val best=sorted.firstOrNull()?:return Pick.None
    val competing=sorted.drop(1).any {
      it.score-best.score<AMBIGUITY_MARGIN && it.wayid!=best.wayid &&
      (it.speed!=best.speed || (it.name.isNotBlank() && best.name.isNotBlank() && it.name!=best.name))
    }
    return if(competing)Pick.Ambiguous else Pick.Best(best)
  }

  private fun angle(a:Double,b:Double)=abs((a-b+540.0)%360.0-180.0)
}
