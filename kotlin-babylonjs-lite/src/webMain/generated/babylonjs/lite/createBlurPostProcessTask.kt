// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a separable Gaussian blur post-process task. Apply twice (horizontal then vertical) for a full 2D blur.
 * @param config - Blur direction, kernel size, and source/target settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The blur post-process task.
 */

external fun createBlurPostProcessTask(
    config: BlurPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): BlurPostProcessTask
