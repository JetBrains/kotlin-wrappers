// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options for ramping an audio parameter's value. */

external interface RampOptions {
    /** Ramp time, in seconds. Clamped to at least the engine's `parameterRampDuration`. */

    var duration: Double?

    /** Ramp shape. Defaults to `"linear"`. */

    var shape: AudioRampShape?
}
