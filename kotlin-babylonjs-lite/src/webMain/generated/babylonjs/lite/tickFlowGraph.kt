// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Per-frame drive: pump the tick event, then advance pending async tasks in a
 *  cancellation-safe loop (a task may be canceled / a new one added mid-loop). */

external fun tickFlowGraph(rt: FgRuntime, deltaMs: Double)
