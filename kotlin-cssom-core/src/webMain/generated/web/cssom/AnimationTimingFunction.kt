// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface AnimationTimingFunction

inline val AnimationTimingFunction.Companion.ease: AnimationTimingFunction
    get() = unsafeCast("ease")

inline val AnimationTimingFunction.Companion.easeIn: AnimationTimingFunction
    get() = unsafeCast("ease-in")

inline val AnimationTimingFunction.Companion.easeInOut: AnimationTimingFunction
    get() = unsafeCast("ease-in-out")

inline val AnimationTimingFunction.Companion.easeOut: AnimationTimingFunction
    get() = unsafeCast("ease-out")

inline val AnimationTimingFunction.Companion.stepEnd: AnimationTimingFunction
    get() = unsafeCast("step-end")

inline val AnimationTimingFunction.Companion.stepStart: AnimationTimingFunction
    get() = unsafeCast("step-start")

inline val AnimationTimingFunction.Companion.linear: AnimationTimingFunction
    get() = unsafeCast("linear")
