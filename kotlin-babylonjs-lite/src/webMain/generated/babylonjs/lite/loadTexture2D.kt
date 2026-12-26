// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Load an image from `url` into a GPU `Texture2D`, generating mipmaps by default.
 *  Results are cached per device by URL + options, so repeated calls with the
 *  same arguments share one texture promise.
 *  @param engine - Engine context.
 *  @param url - Image URL to fetch and decode.
 *  @param opts - Sampler, format, and decode overrides.
 *  @returns A promise resolving to the uploaded `Texture2D`. */

external fun loadTexture2D(
    engine: EngineContext,
    url: String,
    opts: Texture2DOptions? = definedExternally,
): js.promise.Promise<Texture2D>
