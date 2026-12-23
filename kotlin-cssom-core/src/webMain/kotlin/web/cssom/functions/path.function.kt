package web.cssom.functions

import js.reflect.unsafeCast
import web.cssom.BasicShape
import web.cssom.FillRule

inline fun path(
    d: String,
): BasicShape =
    unsafeCast("path($d)")

inline fun path(
    fillRule: FillRule,
    d: String,
): BasicShape =
    unsafeCast("path($fillRule,$d)")
