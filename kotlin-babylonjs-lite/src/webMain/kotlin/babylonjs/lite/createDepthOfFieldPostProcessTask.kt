// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a depth-of-field post-process task. The source image is first reduced
 * to a circle-of-confusion map (from the depth texture + lens parameters), then
 * blurred at one to three decreasing resolutions with CoC-weighted blurs, and
 * finally merged so each pixel transitions smoothly from sharp to blurred based
 * on how far out of focus it is.
 *
 * @param config - Source/depth textures, camera, lens parameters, blur level, and target settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The depth-of-field post-process task.
 */

external fun createDepthOfFieldPostProcessTask(
    config: DepthOfFieldPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): DepthOfFieldPostProcessTask
