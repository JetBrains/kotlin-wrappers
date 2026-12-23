// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Detach every registration of a task without disposing its passes or resources.
 *  Call between graph builds/executions; the caller owns cleanup and consumer rewiring.
 *  @returns Whether the task was registered in the selected graph.
 */

external fun removeTask(target: JsAny /* FrameGraph | SceneContext */, task: Task): Boolean
