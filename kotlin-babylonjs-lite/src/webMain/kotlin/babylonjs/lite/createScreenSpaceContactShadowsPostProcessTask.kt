// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a screen-space contact-shadows post-process task.
 * @param config - Source/depth textures, camera, light direction, and effect parameters.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene.
 * @returns The contact-shadows task. Add it after the source render task.
 */

external fun createScreenSpaceContactShadowsPostProcessTask(
    config: ScreenSpaceContactShadowsPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): ScreenSpaceContactShadowsPostProcessTask
