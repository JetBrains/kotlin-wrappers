// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Audio context state, mirroring the Web Audio `AudioContextState` plus `"interrupted"`. */

@JsUnion
sealed /* union */
external interface AudioEngineState

inline val AudioEngineState.Companion.running: AudioEngineState
    get() = unsafeCast("running")

inline val AudioEngineState.Companion.suspended: AudioEngineState
    get() = unsafeCast("suspended")

inline val AudioEngineState.Companion.closed: AudioEngineState
    get() = unsafeCast("closed")

inline val AudioEngineState.Companion.interrupted: AudioEngineState
    get() = unsafeCast("interrupted")

