// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Fetch an image from `url`, decode it to an `ImageBitmap`, and upload it into
 * `layer` of a texture array. This is the optional URL-loading counterpart to
 * `uploadImageToArrayLayer()`; keeping it a separate function means apps that
 * already hold a decoded source never pull in the fetch/decode path.
 *
 * @param engine - Engine context.
 * @param tex - Target texture array (from `createTexture2DArray`).
 * @param layer - Destination layer index in `[0, tex.layers)`.
 * @param url - Image URL to fetch and decode.
 * @param opts - Flip-Y / premultiply overrides.
 */

external fun loadImageToArrayLayer(
    engine: EngineContext,
    tex: Texture2DArray,
    layer: Double,
    url: String,
    opts: ArrayLayerUploadOptions? = definedExternally,
): js.promise.Promise<js.void.Void>
