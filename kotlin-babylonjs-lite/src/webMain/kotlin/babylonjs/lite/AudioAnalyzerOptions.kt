// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link enableAnalyzer}. */

@JsPlainObject
external interface AudioAnalyzerOptions {
    /** FFT window size (a power of two, `32`–`32768`). Defaults to `2048`. */

    var fftSize: Double?

    /** Minimum power value for the dB range, in dBFS. Defaults to `-100`. */

    var minDecibels: Double?

    /** Maximum power value for the dB range, in dBFS. Defaults to `-30`. */

    var maxDecibels: Double?

    /** Time-averaging constant in `[0, 1]`. Defaults to `0.8`. */

    var smoothing: Double?
}
