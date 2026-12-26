// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createHtmlTexture}. */

@JsPlainObject
external interface HtmlTexture2DOptions : DynamicTexture2DOptions {
    /** Texture width in texels. Default `element.offsetWidth || 256`. */

    var width: Double?

    /** Texture height in texels. Default `element.offsetHeight || 256`. */

    var height: Double?

    /** Re-upload automatically whenever the hosted element changes (native path
     *  only — the SVG fallback is a static snapshot). Default true. */

    var autoUpdate: Boolean?

    /** Present the sampled result upright under Lite's Y-up convention. Baked into
     *  the texture pixels (a GPU V-flip on the native path, an upload `flipY` on the
     *  SVG fallback), so it is correct in any material slot. Set `false` to keep the
     *  element's native top-row-first orientation — required when the texture feeds
     *  a `Sprite2D` atlas, whose cell rects use a top-left origin. Default true. */

    var invertY: Boolean?

    /** Fall back to an SVG `<foreignObject>` static snapshot when the native
     *  HTML-in-Canvas API is unavailable. Default true. */

    var useSvgFallback: Boolean?
}
