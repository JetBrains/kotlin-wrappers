// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Mutable text block data containing glyph runs and the packed per-glyph instance buffer consumed by text renderers. */

@JsPlainObject
external interface TextData {
    /** Live, in-insertion-order view of the runs currently rendered. Mutated by
     *  `updateTextData`. Do not mutate from outside. */

    val runs: js.array.ReadonlyArray<GlyphRun>
}
