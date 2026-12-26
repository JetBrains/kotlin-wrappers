// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a screen-space global-illumination post-process task.
 * @param config - Source/depth textures, camera, and effect parameters.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene.
 * @returns The global-illumination task. Add it after the source render task.
 */

external fun createScreenSpaceGlobalIlluminationPostProcessTask(
    config: ScreenSpaceGlobalIlluminationPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): ScreenSpaceGlobalIlluminationPostProcessTask
