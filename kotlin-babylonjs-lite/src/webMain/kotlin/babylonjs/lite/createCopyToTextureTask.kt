// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a frame-graph task that copies, blits, or resolves one render target color attachment into another. The task chooses the fastest valid path during `record()` based on the configured targets, samples, viewport, and mip level. */

external fun createCopyToTextureTask(
    config: CopyToTextureTaskConfig,
    engine: EngineContext,
    scene: SceneContext,
): CopyToTextureTask
