package web.cssom

import js.reflect.unsafeCast

inline fun <T : JsAny> fallback(
    vararg values: T,
): T =
    unsafeCast(values.toJsArray())
