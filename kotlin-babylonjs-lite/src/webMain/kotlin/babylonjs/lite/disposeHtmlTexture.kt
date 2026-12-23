// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Detach the paint listener and release the GPU texture. Once no other live
 * HTML texture uses the element, restore its original DOM position, `inert`
 * state and `drawable` attribute.
 *
 * @param tex - Target texture from {@link createHtmlTexture}.
 */

external fun disposeHtmlTexture(tex: HtmlTexture2D)
