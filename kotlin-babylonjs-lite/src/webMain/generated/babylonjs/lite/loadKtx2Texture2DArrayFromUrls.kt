// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Fetch separate single-layer KTX2 files and combine them into one `Texture2DArray`.
 * URL order defines array-layer order.
 *
 * @param engine - Engine context.
 * @param urls - Ordered single-layer KTX2 URLs.
 * @param sRGB - Select the `*-srgb` GPU format. Default false.
 */

external fun loadKtx2Texture2DArrayFromUrls(
    engine: EngineContext,
    urls: js.array.VariadicTuple, /* [string, string[]] */
    sRGB: Boolean? = definedExternally,
): js.promise.Promise<Texture2DArray>
