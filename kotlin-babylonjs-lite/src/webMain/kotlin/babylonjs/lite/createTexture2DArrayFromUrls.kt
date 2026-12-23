// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a 2D texture array and populate every layer from a list of image URLs
 * — one URL per layer, in order. All images must decode to the same dimensions
 * (the array's `width`/`height` are taken from the first). This is the
 * highest-level, most ergonomic entry point.
 *
 * @param engine - Engine context.
 * @param urls - One image URL per layer (`urls.length` \>= 1).
 * @param options - Sampler / format overrides, plus the per-layer `invertY` / `premultiplyAlpha` upload flags applied to every layer.
 * @returns A promise resolving to the populated `Texture2DArray`.
 */

external fun createTexture2DArrayFromUrls(
    engine: EngineContext,
    urls: js.array.VariadicTuple, /* [string, string[]] */
    options: TextureArrayFromUrlsOptions? = definedExternally,
): js.promise.Promise<Texture2DArray>
