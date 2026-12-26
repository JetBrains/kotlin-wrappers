// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a `Texture2D` from a tightly-packed RGBA8 byte buffer.
 *
 * @param engine - Engine context.
 * @param data - `width * height * 4` bytes, row-major, top-to-bottom, straight alpha. Pass `null` for a
 *   transparent-black texture to fill later with `updateTexture2DFromPixels`: WebGPU zero-initializes
 *   textures, so no CPU buffer is allocated and nothing is uploaded.
 * @param width - Texture width in pixels (\>= 1).
 * @param height - Texture height in pixels (\>= 1).
 * @param options - Sampler / format overrides.
 */

external fun createTexture2DFromPixels(
    engine: EngineContext,
    `data`: (js.typedarrays.Uint8Array<js.buffer.ArrayBuffer>)?,
    width: Double,
    height: Double,
    options: PixelsTexture2DOptions? = definedExternally,
): Texture2D
