// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a `RenderPass`, wire it to the task currently recording, and return
 *  it. Must be called from inside `Task.record()` so the FG can associate the
 *  new pass with the right task (mirrors BJS `frameGraph.addRenderPass`).
 *
 *  Configure the returned pass with `setRenderPassRenderTarget`,
 *  `setRenderPassExecuteFunc`, etc. before the FG finishes building. */

external fun addRenderPass(target: JsAny /* FrameGraph | SceneContext */, name: String): RenderPass
