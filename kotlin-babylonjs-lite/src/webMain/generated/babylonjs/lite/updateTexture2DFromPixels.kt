// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Update a rectangular region of an existing `Texture2D` from a tightly-packed RGBA8 byte buffer.
 *
 * The texture must have been created with `COPY_DST` usage (as `createTexture2DFromPixels` does).
 * This is the runtime counterpart to `createTexture2DFromPixels` — for data textures the app mutates
 * each frame / on demand (e.g. a terrain carve heightmap stamped by a dig tool).
 *
 * @param engine - Engine context.
 * @param tex - Target texture (from `createTexture2DFromPixels`).
 * @param data - `width * height * 4` bytes for the sub-region, row-major, straight alpha.
 * @param x - Destination origin X in texels (default 0).
 * @param y - Destination origin Y in texels (default 0).
 * @param width - Region width in texels (default `tex.width`).
 * @param height - Region height in texels (default `tex.height`).
 */

external fun updateTexture2DFromPixels(
    engine: EngineContext,
    tex: Texture2D,
    `data`: js.typedarrays.Uint8Array<js.buffer.ArrayBuffer>,
    x: Double? = definedExternally,
    y: Double? = definedExternally,
    width: Double? = definedExternally,
    height: Double? = definedExternally,
)
