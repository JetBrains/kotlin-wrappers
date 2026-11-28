package web.cssom

import js.reflect.unsafeCast

inline fun <T : JsAny> PropertyName(
    value: String,
): PropertyName<T> =
    unsafeCast(value)
