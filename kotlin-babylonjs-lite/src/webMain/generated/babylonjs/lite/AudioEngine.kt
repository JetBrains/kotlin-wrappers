// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * A Babylon Lite audio engine. Pure state — operate on it with the audio
 * functions (`createSoundAsync`, `setMasterVolume`, `disposeAudioEngine`, …).
 */

@JsPlainObject
external interface AudioEngine {
    /** Current context state. Always `"running"` for an offline context. */

    val state: AudioEngineState

    /**
     * The underlying Web Audio context. Use it to build custom source nodes
     * (oscillators, buffers, filters) and route them into the engine via
     * {@link createSoundSourceAsync}, so they share the engine's master bus,
     * unlock handling, and master volume. Typed as `BaseAudioContext` because an
     * `OfflineAudioContext` may back the engine for deterministic rendering.
     */

    val audioContext: web.audio.BaseAudioContext

    /** The audio context's current time, in seconds. */

    val currentTime: Double

    /** Fires whenever {@link state} changes. */

    val onStateChanged: AudioSignal<AudioEngineState>

    /** Fires on every qualifying user gesture (click), not just the first. */

    val onUserGesture: AudioSignal<js.void.Void>
}
