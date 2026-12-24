// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.BorderRadius
import web.cssom.Length
import web.cssom.Round

inline fun inset(
    vertical: Length,
    horizontal: Length,
): BasicShape =
    unsafeCast("inset($vertical $horizontal)")

inline fun inset(
    top: Length,
    horizontal: Length,
    bottom: Length,
): BasicShape =
    unsafeCast("inset($top $horizontal $bottom)")

inline fun inset(
    top: Length,
    right: Length,
    bottom: Length,
    left: Length,
): BasicShape =
    unsafeCast("inset($top $right $bottom $left)")

inline fun inset(
    value: Length,
    round: Round,
    borderRadius: BorderRadius,
): BasicShape =
    unsafeCast("inset($value $round $borderRadius)")

inline fun inset(
    vertical: Length,
    horizontal: Length,
    round: Round,
    borderRadius: BorderRadius,
): BasicShape =
    unsafeCast("inset($vertical $horizontal $round $borderRadius)")

inline fun inset(
    top: Length,
    horizontal: Length,
    bottom: Length,
    round: Round,
    borderRadius: BorderRadius,
): BasicShape =
    unsafeCast("inset($top $horizontal $bottom $round $borderRadius)")

inline fun inset(
    top: Length,
    right: Length,
    bottom: Length,
    left: Length,
    round: Round,
    borderRadius: BorderRadius,
): BasicShape =
    unsafeCast("inset($top $right $bottom $left $round $borderRadius)")
