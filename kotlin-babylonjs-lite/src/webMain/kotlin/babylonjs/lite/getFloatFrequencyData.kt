// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Writes the current frequency-domain data as floats (in dBFS) into `out`,
 * building the analyzer tap on first use. `out` should be sized to the
 * analyzer's `frequencyBinCount` (`fftSize / 2`).
 * @param host - A `StaticSound`, `StreamingSound`, or `AudioBus`.
 * @param out - Destination buffer; values are written in place.
 */

external fun getFloatFrequencyData(host: AudioGraphHost, `out`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)
