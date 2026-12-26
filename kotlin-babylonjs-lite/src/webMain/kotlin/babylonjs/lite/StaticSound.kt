// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A buffer-backed sound. Pure state — drive it with the sound functions. */

@JsPlainObject
external interface StaticSound {
    /** Optional name. */

    val name: String?

    /** The decoded buffer this sound plays. */

    val buffer: SoundBuffer

    /** Current playback state. */

    val state: SoundState

    /** Number of live instances. */

    val instanceCount: Double

    /** Fires when the sound finishes (all instances ended). */

    val onEnded: AudioSignal<StaticSound>
}
