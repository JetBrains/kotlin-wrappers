// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Writes the current time-domain (waveform) data as unsigned bytes into `out`,
 * building the analyzer tap on first use. Each sample is centered on `128`.
 * `out` should be sized to the analyzer's `fftSize`.
 * @param host - A `StaticSound`, `StreamingSound`, or `AudioBus`.
 * @param out - Destination buffer; values are written in place.
 */

external fun getByteTimeDomainData(host: AudioGraphHost, `out`: js.typedarrays.Uint8Array<js.buffer.ArrayBuffer>)
