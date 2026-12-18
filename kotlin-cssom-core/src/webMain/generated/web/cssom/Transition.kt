// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Transition

inline val Transition.Companion.ease: Transition
    get() = unsafeCast("ease")

inline val Transition.Companion.easeIn: Transition
    get() = unsafeCast("ease-in")

inline val Transition.Companion.easeInOut: Transition
    get() = unsafeCast("ease-in-out")

inline val Transition.Companion.easeOut: Transition
    get() = unsafeCast("ease-out")

inline val Transition.Companion.stepEnd: Transition
    get() = unsafeCast("step-end")

inline val Transition.Companion.stepStart: Transition
    get() = unsafeCast("step-start")

inline val Transition.Companion.linear: Transition
    get() = unsafeCast("linear")

inline val Transition.Companion.all: Transition
    get() = unsafeCast("all")

inline val Transition.Companion.allowDiscrete: Transition
    get() = unsafeCast("allow-discrete")

inline fun Transition(
    property: TransitionProperty,
    duration: Time,
    timingFunction: TransitionTimingFunction,
): Transition =
    unsafeCast("$property $duration $timingFunction")

inline fun Transition(
    property: TransitionProperty,
    duration: Time,
    delay: Time,
): Transition =
    unsafeCast("$property $duration $delay")

inline fun Transition(
    property: TransitionProperty,
    duration: Time,
    timingFunction: TransitionTimingFunction,
    delay: Time,
): Transition =
    unsafeCast("$property $duration $timingFunction $delay")
