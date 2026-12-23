// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a 2D texture array from a tightly-packed RGBA8 byte buffer covering **every**
 * layer — the array analog of `createTexture3DFromPixels`, and the raw-bytes
 * counterpart to {@link createTexture2DArrayFromUrls}. Use it when the layer contents
 * are CPU-generated (procedural tiles, decoded asset payloads, lookup tables) rather
 * than decoded images.
 *
 * If the array is created with mipmaps, a full mip chain is generated for each layer
 * after the upload.
 *
 * @param engine - Engine context.
 * @param data - `width * height * layers * 4` bytes, RGBA8, layer-major (all of layer 0's rows, then layer 1's, ...).
 * @param width - Layer width in texels (\>= 1).
 * @param height - Layer height in texels (\>= 1).
 * @param layers - Number of array layers (\>= 1).
 * @param options - Sampler / format overrides.
 */

external fun createTexture2DArrayFromPixels(
    engine: EngineContext,
    `data`: js.typedarrays.Uint8Array<js.buffer.ArrayBuffer>,
    width: Double,
    height: Double,
    layers: Double,
    options: TextureArrayOptions? = definedExternally,
): Texture2DArray
