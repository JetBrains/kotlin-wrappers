// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a frame-graph task that rebuilds `pyramid` from `source()` into the FRAME command encoder each frame.
 *  Order it right after the pass that produces the depth (e.g. `addTaskAfter(scene, task, depthPrepassTask)`) so
 *  the pyramid reflects THIS frame's depth. A `Texture2D` source must match the pyramid's size (resize the pyramid
 *  with it); a render-target source resizes the pyramid automatically. */

external fun createDepthPyramidTask(
    engine: EngineContext,
    scene: SceneContext,
    opts: JsAny, /* DepthPyramidTaskOptions | DepthPyramidRenderTargetTaskOptions */
): Task
