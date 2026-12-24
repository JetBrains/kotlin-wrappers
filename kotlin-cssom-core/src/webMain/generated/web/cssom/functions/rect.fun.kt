// Automatically generated - do not modify!

package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.AutoLength
import web.cssom.BasicShape
import web.cssom.BorderRadius
import web.cssom.Round

inline fun rect(
    top: AutoLength,
    right: AutoLength,
    bottom: AutoLength,
    left: AutoLength,
): BasicShape =
    unsafeCast("rect($top $right $bottom $left)")

inline fun rect(
    top: AutoLength,
    right: AutoLength,
    bottom: AutoLength,
    left: AutoLength,
    round: Round,
    borderRadius: BorderRadius,
): BasicShape =
    unsafeCast("rect($top $right $bottom $left $round $borderRadius)")
