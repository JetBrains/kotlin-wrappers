// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a post-process task that blends the image toward grayscale.
 * @param config - Source/target settings and desaturation `degree`.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The black-and-white post-process task.
 */

external fun createBlackAndWhitePostProcessTask(
    config: BlackAndWhitePostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): BlackAndWhitePostProcessTask
