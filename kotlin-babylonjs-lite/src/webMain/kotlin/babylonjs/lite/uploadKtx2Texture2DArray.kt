// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Decode an in-memory multi-layer KTX2 container and upload every layer of its mip chain to a
 * `Texture2DArray`. The buffer counterpart to {@link loadKtx2Texture2DArray} — use it when the bytes are
 * already in hand (an ArrayBuffer from a zip, an XHR, or a glTF binary chunk).
 * Unlike the compatibility-oriented `createTexture2DArrayFromKtx2`, this native path preserves the
 * decoder-selected GPU format and every authored mip instead of forcing RGBA8 and regenerating mips.
 *
 * @param engine - Engine context.
 * @param buffer - Raw `.ktx2` file bytes with `layerCount` \>= 1.
 * @param sRGB - Select the `*-srgb` GPU format. Default false.
 */

external fun uploadKtx2Texture2DArray(
    engine: EngineContext,
    buffer: js.buffer.ArrayBuffer,
    sRGB: Boolean? = definedExternally,
): js.promise.Promise<Texture2DArray>
