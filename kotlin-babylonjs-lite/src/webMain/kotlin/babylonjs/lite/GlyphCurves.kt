// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Complete outline data for one glyph id, ready to be packed into a `GlyphStorage` atlas. */

@JsPlainObject
external interface GlyphCurves {
    val glyphId: Double
    val curves: js.array.ReadonlyArray<QuadCurve>
    val bounds: GlyphBounds
}
