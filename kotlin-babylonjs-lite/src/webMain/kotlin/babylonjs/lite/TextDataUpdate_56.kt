// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface TextDataUpdate_56 {
    /** Rebuild runs and/or swap to a different storage. Both `runs` and `storage`
     *  are optional; missing fields default to the TextData's current value, so
     *  `{ update: "reset" }` with neither performs a pure compaction pass that
     *  re-lays-out the slot allocator without dead slots or gaps.
     *  Invalidates any previously-passed `GlyphRun` references when `runs` is set. */

    val update: String /* "reset" */
    val runs: (js.array.ReadonlyArray<GlyphRun>)?
    val storage: GlyphStorage?
}
