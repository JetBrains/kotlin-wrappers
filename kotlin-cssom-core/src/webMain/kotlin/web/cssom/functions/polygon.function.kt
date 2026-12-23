package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.FillRule
import web.cssom.Length
import web.cssom.Round

inline fun polygon(
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon(${points.joinToString(",") { "${it.first} ${it.second}" }})")

inline fun polygon(
    fillRule: FillRule,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($fillRule,${points.joinToString(",") { "${it.first} ${it.second}" }})")

inline fun polygon(
    round: Round,
    radius: Length,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($round $radius,${points.joinToString(",") { "${it.first} ${it.second}" }})")

inline fun polygon(
    fillRule: FillRule,
    round: Round,
    radius: Length,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($fillRule $round $radius,${points.joinToString(",") { "${it.first} ${it.second}" }})")
