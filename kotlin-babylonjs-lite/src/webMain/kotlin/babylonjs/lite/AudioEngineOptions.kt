// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createAudioEngineAsync}. */

@JsPlainObject
external interface AudioEngineOptions {
    /**
     * The audio context to use. Pass an `OfflineAudioContext` for deterministic,
     * faster-than-realtime rendering (used by the audio test suite). When omitted
     * a real-time `AudioContext` is created.
     */

    var audioContext: (web.audio.BaseAudioContext)?

    /** Master output volume. Defaults to `1`. */

    var volume: Double?

    /** Default parameter ramp smoothing, in seconds. Defaults to `0.01`. */

    var parameterRampDuration: Double?

    /** Auto-resume the context on user interaction (click). Defaults to `true`. */

    var resumeOnInteraction: Boolean?

    /** Auto-resume the context if the browser pauses playback. Defaults to `true`. */

    var resumeOnPause: Boolean?

    /** Retry interval (ms) for `resumeOnPause`. Defaults to `1000`. */

    var resumeOnPauseRetryInterval: Double?
}
