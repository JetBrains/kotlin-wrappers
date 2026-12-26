// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface TextDataUpdate_57 {
    /** Append a new run to the live runs list, or insert it before the run currently at
     *  `insertBefore`. The run's `curveSet` must already exist in the bound storage. */

    val update: String /* "addRun" */
    val run: GlyphRun

    /** Index in `data.runs` to insert before. Default = append at end. */

    val insertBefore: Double?
}
