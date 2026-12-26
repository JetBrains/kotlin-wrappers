// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A streaming, media-element-backed sound. Pure state — drive it with the streaming-sound functions. */

@JsPlainObject
external interface StreamingSound {
    /** Optional name. */

    val name: String?

    /** Current playback state. */

    val state: SoundState

    /** Number of live instances. */

    val instanceCount: Double

    /** Number of instances that have finished preloading. */

    val preloadCompletedCount: Double

    /** Fires when the sound finishes (all instances ended). */

    val onEnded: AudioSignal<StreamingSound>
}
