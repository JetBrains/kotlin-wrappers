// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a post-process task that simulates chromatic aberration by shifting color channels outward from a center point.
 * @param config - Aberration parameters and source/target settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The chromatic-aberration post-process task.
 */

external fun createChromaticAberrationPostProcessTask(
    config: ChromaticAberrationPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): ChromaticAberrationPostProcessTask
