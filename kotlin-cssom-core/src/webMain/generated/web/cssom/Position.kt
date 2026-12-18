// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Position

inline val Position.Companion.absolute: Position
    get() = unsafeCast("absolute")

inline val Position.Companion.fixed: Position
    get() = unsafeCast("fixed")

inline val Position.Companion.relative: Position
    get() = unsafeCast("relative")

inline val Position.Companion.static: Position
    get() = unsafeCast("static")

inline val Position.Companion.sticky: Position
    get() = unsafeCast("sticky")
