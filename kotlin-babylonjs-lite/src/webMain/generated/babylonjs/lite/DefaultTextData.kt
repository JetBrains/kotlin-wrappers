// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Convenience text-data variant that owns its `GlyphStorage` and exposes the laid-out
 *  pixel-space `width` / `height` of the text block. Produced by `createDefaultTextData`. */

@JsPlainObject
external interface DefaultTextData : TextData {
    /** Pixel-space width of the laid-out run (max line width). */

    val width: Double

    /** Pixel-space height of the laid-out run (lines × line-height). */

    val height: Double
}
