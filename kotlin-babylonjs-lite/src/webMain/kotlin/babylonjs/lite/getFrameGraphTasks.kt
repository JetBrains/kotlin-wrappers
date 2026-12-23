// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Returns the tasks registered on a frame graph, in execution order.
 * The returned array is the graph's live task list (not a snapshot): it reflects later
 * task additions/removals and is emptied by dispose. Do not mutate it; copy it if a stable
 * snapshot is needed. Composite tasks appear once; their internal sub-passes are not listed.
 */

external fun getFrameGraphTasks(frameGraph: FrameGraph): js.array.ReadonlyArray<Task>
