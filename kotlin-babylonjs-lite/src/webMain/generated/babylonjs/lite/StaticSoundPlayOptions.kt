// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Per-play overrides for {@link playSound}. */

@JsPlainObject
external interface StaticSoundPlayOptions {
    /** Play duration in seconds (`0` = full buffer). */

    var duration: Double?

    /** Loop playback. */

    var loop: Boolean?

    /** Loop end point in seconds. */

    var loopEnd: Double?

    /** Loop start point in seconds. */

    var loopStart: Double?

    /** Detune of this instance, in cents. Defaults to the sound's `pitch`. */

    var pitch: Double?

    /** Playback rate multiplier of this instance. Defaults to the sound's `playbackRate`. */

    var playbackRate: Double?

    /** Start offset in seconds. */

    var startOffset: Double?

    /** Per-instance volume. */

    var volume: Double?

    /** Delay before playback starts, in seconds. */

    var waitTime: Double?
}
