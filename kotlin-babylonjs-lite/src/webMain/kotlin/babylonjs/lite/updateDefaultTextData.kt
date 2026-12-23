// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Re-shape `text` and apply the new run via `updateTextData(replaceRun)`. New glyphs are
 *  added to the storage in place. When `textColor` is omitted, the live run's existing
 *  `defaultColor` is preserved (so any caller-driven color override survives a text re-shape). */

external fun updateDefaultTextData(
    `data`: DefaultTextData,
    text: String,
    textColor: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)? = definedExternally,
)
