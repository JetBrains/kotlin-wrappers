// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A node instance — PURE DATA describing topology + config only. */

external interface FgBlock {
    val id: String

    /** `FgBlockType` value or a `"module/Name"` custom identifier. */

    val type: String
    val config: (js.objects.Record<JsString, JsAny?>)?
    val dataIn: js.array.ReadonlyArray<FgDataSocket>
    val dataOut: js.array.ReadonlyArray<FgDataSocket>
    val signalIn: js.array.ReadonlyArray<FgSignalSocket>
    val signalOut: js.array.ReadonlyArray<FgSignalSocket>

    /** Declared by event blocks; which bus event activates them. */

    val event: FgEventType?
}
