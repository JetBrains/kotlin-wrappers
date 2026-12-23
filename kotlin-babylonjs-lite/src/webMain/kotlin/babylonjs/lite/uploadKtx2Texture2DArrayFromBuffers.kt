// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Decode separate single-layer KTX2 files and upload them as one `Texture2DArray`.
 * Source `buffers[i]` becomes array layer `i`. Every source must transcode to the
 * same format and expose the same dimensions and authored mip chain.
 *
 * @param engine - Engine context.
 * @param buffers - Ordered single-layer KTX2 buffers.
 * @param sRGB - Select the `*-srgb` GPU format. Default false.
 */

external fun uploadKtx2Texture2DArrayFromBuffers(
    engine: EngineContext,
    buffers: js.array.VariadicTuple, /* [ArrayBuffer | ArrayBufferView, (ArrayBuffer | ArrayBufferView)[]] */
    sRGB: Boolean? = definedExternally,
): js.promise.Promise<Texture2DArray>
