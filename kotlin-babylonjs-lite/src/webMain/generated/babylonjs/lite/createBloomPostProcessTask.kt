// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a bloom post-process task by chaining highlight extraction, separable blur, and a merge pass.
 * @param config - Bloom parameters and source/target settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The bloom post-process task.
 */

external fun createBloomPostProcessTask(
    config: BloomPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): BloomPostProcessTask
