// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Accumulators for a single shader stage. */

external interface StageState {
    /** Top-level helper declarations (functions, constants) keyed by canonical id. */

    val helpers: js.collections.JsMap<JsString, JsString>

    /** Statements emitted inside main(). */

    val body: js.array.ReadonlyArray<JsString>

    /** Memoized (blockId, outputName) → expr for already-emitted values in this stage. */

    val memo: js.collections.JsMap<JsString, NodeExpr>
}
