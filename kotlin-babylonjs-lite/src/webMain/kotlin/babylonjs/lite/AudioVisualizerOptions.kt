// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createAudioVisualizer}. */

@JsPlainObject
external interface AudioVisualizerOptions {
    /** FFT window size (a power of two). Defaults to `2048`. */

    var fftSize: Double?

    /** Analyzer time-averaging constant in `[0, 1]`. Defaults to `0.8`. */

    var smoothing: Double?

    /** What to draw. Defaults to `"both"`. */

    var mode: AudioVisualizerMode?

    /** Canvas background fill. Defaults to `"#101014"`. */

    var backgroundColor: String?

    /** Frequency-bar color. Defaults to `"#4fc3f7"`. */

    var barColor: String?

    /** Waveform line color. Defaults to `"#ffffff"`. */

    var waveformColor: String?
}
