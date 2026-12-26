// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface TextDataUpdate_59 {
    /** Replace one run's contents in place. The new run takes the slot in `data.runs`
     *  that the previous run occupied. Cheapest when the new run has the same glyph
     *  count and the same `curveSet` as the previous one. */

    val update: String /* "replaceRun" */
    val previous: JsAny /* GlyphRun | number */
    val run: GlyphRun
}
