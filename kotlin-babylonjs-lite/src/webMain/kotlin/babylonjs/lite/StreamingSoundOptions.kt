// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createStreamingSoundAsync}. */

@JsPlainObject
external interface StreamingSoundOptions {
    /** Play immediately once ready. Defaults to `false`. */

    var autoplay: Boolean?

    /** Loop playback. Defaults to `false`. */

    var loop: Boolean?

    /** Maximum simultaneous instances. Defaults to `Infinity`. */

    var maxInstances: Double?

    /** Output bus. Defaults to the engine's default main bus. */

    var outBus: PrimaryAudioBus?

    /** Number of instances to preload. Defaults to `1`. */

    var preloadCount: Double?

    /** Start offset in seconds. Defaults to `0`. */

    var startOffset: Double?

    /** Initial volume. Defaults to `1`. */

    var volume: Double?
}
