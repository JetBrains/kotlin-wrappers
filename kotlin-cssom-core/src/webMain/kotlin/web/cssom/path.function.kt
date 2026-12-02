package web.cssom

import js.reflect.unsafeCast

inline fun path(
    d: String,
): BasicShape =
    unsafeCast("path($d)")

inline fun path(
    fillRule: FillRule,
    d: String,
): BasicShape =
    unsafeCast("path($fillRule, $d)")
