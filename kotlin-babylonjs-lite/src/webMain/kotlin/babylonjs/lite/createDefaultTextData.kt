// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Shape `text` with the default layout, extract glyph curves, and bundle into a
 *  `DefaultTextData`. `textColor` is applied as the run's defaultColor (per-glyph color
 *  overrides remain available via direct `updateTextData(replaceRun)` calls).
 *
 *  The returned `DefaultTextData` owns its underlying `GlyphStorage` — release both with
 *  `disposeDefaultTextData(data)`. */

external fun createDefaultTextData(
    font: Font,
    fontSizePx: Double,
    text: String,
    textColor: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)? = definedExternally,
    options: TextLayoutOptions? = definedExternally,
): DefaultTextData
