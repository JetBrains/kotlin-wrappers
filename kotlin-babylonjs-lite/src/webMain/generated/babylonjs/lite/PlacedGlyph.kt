// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Positioned glyph instance in pixel space, usually produced by layout before being packed into a `GlyphRun`. */

@JsPlainObject
external interface PlacedGlyph {
    val glyphId: Double

    /** Pixel position of glyph baseline origin. */

    val x: Double
    val y: Double

    /** Optional per-glyph color as linear RGBA in [0,1]. When present this overrides the
     *  run's `defaultColor` for this glyph. When omitted, the glyph falls back to the run's
     *  `defaultColor`, and if that is also omitted, to opaque white. The rendered alpha is
     *  additionally scaled by the whole-block opacity (e.g. `TextRenderable.opacity`). */

    val color: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?
}
