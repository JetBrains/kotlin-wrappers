// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a frame-graph task that applies the scene's image-processing settings
 * (exposure, contrast, tone mapping) to a color source and draws it to the swapchain.
 * @param config - The color source to process.
 * @param engine - The owning engine.
 * @param scene - The scene whose `imageProcessing` settings drive the effect.
 * @returns The task to add to the frame graph.
 */

external fun createImageProcessingTask(
    config: ImageProcessingTaskConfig,
    engine: EngineContext,
    scene: SceneContext,
): Task
