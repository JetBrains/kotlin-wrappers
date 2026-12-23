// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface SoundState

inline val SoundState.Companion.Stopping: SoundState
    get() = unsafeCast(0)

inline val SoundState.Companion.Stopped: SoundState
    get() = unsafeCast(1)

inline val SoundState.Companion.Starting: SoundState
    get() = unsafeCast(2)

inline val SoundState.Companion.Started: SoundState
    get() = unsafeCast(3)

inline val SoundState.Companion.FailedToStart: SoundState
    get() = unsafeCast(4)

inline val SoundState.Companion.Paused: SoundState
    get() = unsafeCast(5)

