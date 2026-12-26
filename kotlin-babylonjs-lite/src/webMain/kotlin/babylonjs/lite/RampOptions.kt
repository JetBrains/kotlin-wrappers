// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for ramping an audio parameter's value. */

@JsPlainObject
external interface RampOptions {
    /** Ramp time, in seconds. Clamped to at least the engine's `parameterRampDuration`. */

    var duration: Double?

    /** Ramp shape. Defaults to `"linear"`. */

    var shape: AudioRampShape?
}
