package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.FillRule
import web.cssom.Length
import web.cssom.Round

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/polygon)
 */
inline fun polygon(
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon(${points.toParameter()})")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/polygon)
 */
inline fun polygon(
    fillRule: FillRule,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($fillRule,${points.toParameter()})")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/polygon)
 */
inline fun polygon(
    round: Round,
    radius: Length,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($round $radius,${points.toParameter()})")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/CSS/Reference/Values/basic-shape/polygon)
 */
inline fun polygon(
    fillRule: FillRule,
    round: Round,
    radius: Length,
    vararg points: Pair<Length, Length>,
): BasicShape =
    unsafeCast("polygon($fillRule $round $radius,${points.toParameter()})")

@PublishedApi
internal inline fun Array<out Pair<Length, Length>>.toParameter(): String =
    joinToString(",") { [x, y] -> "$x $y" }
