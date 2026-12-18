// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface AnimationPlayState

inline val AnimationPlayState.Companion.paused: AnimationPlayState
    get() = unsafeCast("paused")

inline val AnimationPlayState.Companion.running: AnimationPlayState
    get() = unsafeCast("running")
