// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a task that writes one GPU timestamp into `query` at its position in the task order, as an empty compute pass,
 * in a frame graph or a direct compute submission. Place timestamp tasks around the tasks to measure. With `resolve`,
 * the task also resolves every timestamp written into the same command encoder since the previous resolve and copies
 * them out in that encoder; `readComputeTimestamps` returns them once the encoder has been submitted. The task has no
 * dispatches of its own; dispatches added to it never run.
 */

external fun createComputeTimestampTask(
    query: ComputeTimestampQuery,
    name: String? = definedExternally,
    resolve: Boolean? = definedExternally,
): ComputeTask
