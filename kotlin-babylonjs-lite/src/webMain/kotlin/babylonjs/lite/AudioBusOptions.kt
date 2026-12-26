// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createAudioBusAsync}. */

@JsPlainObject
external interface AudioBusOptions {
    /** Initial volume. Defaults to `1`. */

    var volume: Double?

    /** Output bus. Defaults to the engine's default main bus. */

    var outBus: PrimaryAudioBus?
}
