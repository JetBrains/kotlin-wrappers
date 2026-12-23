// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Ask the texture to refresh from the current DOM state. On the native path this
 * schedules a `paint` (`canvas.requestPaint()`) whose listener performs the copy;
 * on the fallback path it rasterises the SVG snapshot immediately.
 *
 * @param engine - Engine context.
 * @param tex - Target texture from {@link createHtmlTexture}.
 */

external fun requestHtmlTextureUpdate(engine: EngineContext, tex: HtmlTexture2D)
