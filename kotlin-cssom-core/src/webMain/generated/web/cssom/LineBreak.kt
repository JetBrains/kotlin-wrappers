// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface LineBreak

inline val LineBreak.Companion.anywhere: LineBreak
    get() = unsafeCast("anywhere")

inline val LineBreak.Companion.loose: LineBreak
    get() = unsafeCast("loose")

inline val LineBreak.Companion.strict: LineBreak
    get() = unsafeCast("strict")
