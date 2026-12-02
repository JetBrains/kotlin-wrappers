package web.cssom

import js.reflect.unsafeCast

inline fun polygon(
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon(${points.joinToString(", ") { "${it.first} ${it.second}" }})")

inline fun polygon(
    fillRule: FillRule,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($fillRule, ${points.joinToString(", ") { "${it.first} ${it.second}" }})")

inline fun polygon(
    round: Round,
    radius: Length,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($round $radius, ${points.joinToString(", ") { "${it.first} ${it.second}" }})")

inline fun polygon(
    fillRule: FillRule,
    round: Round,
    radius: Length,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($fillRule $round $radius, ${points.joinToString(", ") { "${it.first} ${it.second}" }})")
