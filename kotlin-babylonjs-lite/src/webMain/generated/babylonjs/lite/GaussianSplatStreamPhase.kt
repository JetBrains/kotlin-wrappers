// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface GaussianSplatStreamPhase

inline val GaussianSplatStreamPhase.Companion.bootstrap: GaussianSplatStreamPhase
    get() = unsafeCast("bootstrap")

inline val GaussianSplatStreamPhase.Companion.streaming: GaussianSplatStreamPhase
    get() = unsafeCast("streaming")

inline val GaussianSplatStreamPhase.Companion.idle: GaussianSplatStreamPhase
    get() = unsafeCast("idle")

inline val GaussianSplatStreamPhase.Companion.budgetLimited: GaussianSplatStreamPhase
    get() = unsafeCast("budget-limited")

inline val GaussianSplatStreamPhase.Companion.error: GaussianSplatStreamPhase
    get() = unsafeCast("error")

inline val GaussianSplatStreamPhase.Companion.disposed: GaussianSplatStreamPhase
    get() = unsafeCast("disposed")

