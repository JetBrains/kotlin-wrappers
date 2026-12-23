// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a task that zeroes storage-buffer ranges at its position in the task order. In a frame graph or a direct
 * compute submission (`submitComputeTasks`, `submitComputeTasksWithReadback`) its `clearBuffer` commands are recorded
 * into the current command encoder after earlier tasks and before later ones, without opening a compute pass. Typical
 * uses reset atomic counters, histogram bins or indirect-argument counts before the task that accumulates into them.
 * The task has no dispatches of its own; dispatches added to it never run.
 */

external fun createStorageBufferClearTask(
    engine: EngineContext,
    clears: (js.array.ReadonlyArray<StorageBufferClear>)? = definedExternally,
    name: String? = definedExternally,
): ComputeTask
