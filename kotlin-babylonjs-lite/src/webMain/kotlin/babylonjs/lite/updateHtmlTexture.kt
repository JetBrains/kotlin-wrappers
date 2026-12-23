// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Upload the current pixels of the hosted element into the texture. On the native
 * path this is a single `drawElementImageToTexture` and **must run inside a paint
 * event** — normally the internal paint listener calls it; call
 * {@link requestHtmlTextureUpdate} to trigger a refresh from application code.
 * When the native API is unavailable it rasterises the SVG fallback (async).
 *
 * @param engine - Engine context.
 * @param tex - Target texture from {@link createHtmlTexture}.
 * @param invertY - Override the upright-orientation flag for this upload.
 */

external fun updateHtmlTexture(engine: EngineContext, tex: HtmlTexture2D, invertY: Boolean? = definedExternally)
