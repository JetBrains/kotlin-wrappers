// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Writes the current time-domain (waveform) data as floats in `[-1, 1]` into
 * `out`, building the analyzer tap on first use. `out` should be sized to the
 * analyzer's `fftSize`.
 * @param host - A `StaticSound`, `StreamingSound`, or `AudioBus`.
 * @param out - Destination buffer; values are written in place.
 */

external fun getFloatTimeDomainData(host: AudioGraphHost, `out`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)
