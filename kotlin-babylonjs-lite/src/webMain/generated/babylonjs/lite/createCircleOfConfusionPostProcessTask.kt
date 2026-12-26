// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a circle-of-confusion post-process task. The output is a grayscale map
 * where 0 = in focus and 1 = maximally out of focus, computed from the supplied
 * depth texture and the lens parameters (the usual first stage of a depth-of-field
 * pipeline). See https://developer.nvidia.com/gpugems/GPUGems/gpugems_ch23.html.
 *
 * @param config - Depth texture, camera, lens parameters and source/target settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The circle-of-confusion post-process task.
 */

external fun createCircleOfConfusionPostProcessTask(
    config: CircleOfConfusionPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): CircleOfConfusionPostProcessTask
