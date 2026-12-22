package com.pt2vhf.speedalert

/**
 * Text of the line under the road name. Since 1.0.11 a found road shows no data source
 * ("OSM OFFLINE • bloco …"), only the road name; statuses explaining a missing limit stay.
 * Purely visual: matching and alerts are unchanged.
 */
object RoadText {
  const val NOT_FOUND="VIA OU LIMITE NÃO CADASTRADO"
  const val AMBIGUOUS="VIA AMBÍGUA"

  fun result(pick:RoadMatcher.Pick):Roads.Result=when(pick) {
    RoadMatcher.Pick.None -> Roads.Result(null,NOT_FOUND)
    RoadMatcher.Pick.Ambiguous -> Roads.Result(null,AMBIGUOUS)
    is RoadMatcher.Pick.Best -> pick.candidate.let {
      Roads.Result(it.speed,"",it.name.ifBlank{"Via não identificada"},it.wayid)
    }
  }

  fun withManual(manual:Boolean,source:String)=when {
    !manual -> source
    source.isBlank() -> "MANUAL"
    else -> "MANUAL • $source"
  }
}
