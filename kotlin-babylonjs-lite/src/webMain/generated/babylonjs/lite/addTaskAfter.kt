// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Insert a task immediately AFTER another task in execute order. Accepts a FrameGraph or a SceneContext.
 *  If `after` is not found, the task is appended at the end (matching `addTaskBefore`'s fallback). */

external fun addTaskAfter(target: JsAny /* FrameGraph | SceneContext */, task: Task, after: Task)
