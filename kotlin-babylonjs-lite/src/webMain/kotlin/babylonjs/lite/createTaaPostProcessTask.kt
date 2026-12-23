// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a Temporal Anti-Aliasing post-process task.
 * @param config - Source texture + source render task, blend factor, sample count.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene.
 * @returns The TAA post-process task. Add it at the end of the frame-graph chain.
 */

external fun createTaaPostProcessTask(
    config: TaaPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): TaaPostProcessTask
