// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface AnimationDirection

inline val AnimationDirection.Companion.alternate: AnimationDirection
    get() = unsafeCast("alternate")

inline val AnimationDirection.Companion.alternateReverse: AnimationDirection
    get() = unsafeCast("alternate-reverse")

inline val AnimationDirection.Companion.reverse: AnimationDirection
    get() = unsafeCast("reverse")
