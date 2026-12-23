// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enables (or reconfigures) frequency/amplitude analysis on a sound or bus,
 * building the analyzer tap on first use. Pulls the analyzer module only when
 * called.
 * @param host - A `StaticSound`, `StreamingSound`, or `AudioBus`.
 * @param options - Analyzer options (fftSize, dB range, smoothing).
 */

external fun enableAnalyzer(host: AudioGraphHost, options: AudioAnalyzerOptions? = definedExternally)
