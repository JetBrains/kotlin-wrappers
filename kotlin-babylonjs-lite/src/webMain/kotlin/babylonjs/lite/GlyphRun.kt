// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Batch of placed glyphs that all use the same curve set and font-unit-to-pixel scale. */

@JsPlainObject
external interface GlyphRun {
    /** Which curve set this run's glyph ids index into. */

    val curveSet: CurveSetId
    val glyphs: js.array.ReadonlyArray<PlacedGlyph>

    /** Font-units → pixels scale used by the layout. */

    val pixelsPerFontUnit: Double

    /** Optional default color for every glyph in this run, as linear RGBA in [0,1]. A glyph's
     *  own `PlacedGlyph.color` takes precedence over this. When omitted, glyphs default to
     *  opaque white. The rendered alpha is additionally scaled by the whole-block opacity. */

    val defaultColor: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?
}
