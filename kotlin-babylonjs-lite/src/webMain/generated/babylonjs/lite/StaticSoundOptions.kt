// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createSoundAsync}. */

@JsPlainObject
external interface StaticSoundOptions : SoundBufferOptions {
    /** Play immediately once ready. Defaults to `false`. */

    var autoplay: Boolean?

    /** Play duration in seconds (`0` = full buffer). Defaults to `0`. */

    var duration: Double?

    /** Loop playback. Defaults to `false`. */

    var loop: Boolean?

    /** Loop end point in seconds. Defaults to `0`. */

    var loopEnd: Double?

    /** Loop start point in seconds. Defaults to `0`. */

    var loopStart: Double?

    /** Maximum simultaneous instances. Defaults to `Infinity`. */

    var maxInstances: Double?

    /** Output bus. Defaults to the engine's default main bus. */

    var outBus: PrimaryAudioBus?

    /** Detune in cents. Defaults to `0`. */

    var pitch: Double?

    /** Playback rate multiplier. Defaults to `1`. */

    var playbackRate: Double?

    /** Start offset in seconds. Defaults to `0`. */

    var startOffset: Double?

    /** Initial volume. Defaults to `1`. */

    var volume: Double?
}
