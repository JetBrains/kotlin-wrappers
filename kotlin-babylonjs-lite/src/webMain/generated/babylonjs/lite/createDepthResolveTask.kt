// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a frame-graph task that resolves `sourceTexture`'s multisampled depth into `targetTexture`'s
 *  single-sample depth. Add it AFTER the source render task and BEFORE any depth-sampling consumer. */

external fun createDepthResolveTask(config: DepthResolveTaskConfig, engine: EngineContext, scene: SceneContext): Task
