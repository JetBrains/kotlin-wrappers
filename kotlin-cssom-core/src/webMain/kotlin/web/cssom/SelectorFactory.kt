package web.cssom

import js.reflect.unsafeCast

external interface SelectorFactory

inline fun SelectorFactory(
    syntax: String,
): SelectorFactory =
    unsafeCast(syntax)
