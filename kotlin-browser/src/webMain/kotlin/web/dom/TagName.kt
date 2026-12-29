package web.dom

import js.reflect.unsafeCast

sealed /* opaque */
external interface TagName<out T : Element>

inline fun <T : Element> TagName(
    value: String,
): TagName<T> =
    unsafeCast(value)
