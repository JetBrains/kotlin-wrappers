// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A parsed graph — pure data. */

external interface FgGraph {
    val blocks: js.array.ReadonlyArray<FgBlock>

    /** id → block index, for O(1) edge resolution (built by the parser/builder). */

    val byId: js.objects.Record<JsString, JsNumber>

    /** Declared graph variables: name → type + initial value. */

    val variables: js.objects.Record<JsString, FgGraph_16>
}
