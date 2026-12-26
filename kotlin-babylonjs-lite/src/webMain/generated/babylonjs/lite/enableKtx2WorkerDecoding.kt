// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Transcode KTX2/Basis textures in a pool of Web Workers instead of on the main thread. Call once, before or
 *  after `setKtx2DecoderUrl`, but before the first KTX2 texture loads; later calls are ignored. Falls back to the
 *  main-thread decoder when `Worker` is unavailable or no worker can initialise the decoder. */

external fun enableKtx2WorkerDecoding(options: Ktx2WorkerDecodingOptions? = definedExternally)
