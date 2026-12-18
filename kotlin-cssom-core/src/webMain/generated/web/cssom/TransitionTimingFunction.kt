// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface TransitionTimingFunction

inline val TransitionTimingFunction.Companion.ease: TransitionTimingFunction
    get() = unsafeCast("ease")

inline val TransitionTimingFunction.Companion.easeIn: TransitionTimingFunction
    get() = unsafeCast("ease-in")

inline val TransitionTimingFunction.Companion.easeInOut: TransitionTimingFunction
    get() = unsafeCast("ease-in-out")

inline val TransitionTimingFunction.Companion.easeOut: TransitionTimingFunction
    get() = unsafeCast("ease-out")

inline val TransitionTimingFunction.Companion.stepEnd: TransitionTimingFunction
    get() = unsafeCast("step-end")

inline val TransitionTimingFunction.Companion.stepStart: TransitionTimingFunction
    get() = unsafeCast("step-start")

inline val TransitionTimingFunction.Companion.linear: TransitionTimingFunction
    get() = unsafeCast("linear")
