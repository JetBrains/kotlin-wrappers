// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Re-upload one mip level of every layer of a texture array from a tightly-packed
 * RGBA8 byte buffer. This is the runtime counterpart to
 * {@link createTexture2DArrayFromPixels}.
 *
 * Uploading the base level (`mipLevel = 0`) of a mipmapped array regenerates the rest
 * of the chain; uploading an explicit higher level writes only that level, so an
 * application can author its own mip chain level by level.
 *
 * @param engine - Engine context.
 * @param tex - Target texture array (from `createTexture2DArray` / `createTexture2DArrayFromPixels`).
 * @param data - `mipWidth * mipHeight * tex.layers * 4` bytes, RGBA8, layer-major.
 * @param mipLevel - Destination mip level (default 0). Level dimensions are `max(1, size >> mipLevel)`.
 */

external fun updateTexture2DArrayFromPixels(
    engine: EngineContext,
    tex: Texture2DArray,
    `data`: js.typedarrays.Uint8Array<js.buffer.ArrayBuffer>,
    mipLevel: Double? = definedExternally,
)
