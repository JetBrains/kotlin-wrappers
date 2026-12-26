// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a TextData bound to `storage`. If `runs` is omitted the TextData starts empty;
 *  runs can be appended later via `updateTextData({ update: "addRun", … })`. */

external fun createTextData(
    storage: GlyphStorage,
    runs: (js.array.ReadonlyArray<GlyphRun>)? = definedExternally,
): TextData
