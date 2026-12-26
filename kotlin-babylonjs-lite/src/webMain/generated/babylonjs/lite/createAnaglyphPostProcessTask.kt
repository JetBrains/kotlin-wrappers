// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a post-process task that merges a left-eye texture with the source (right eye) into a red/cyan anaglyph.
 * @param config - Source/target settings and the left-eye `leftTexture`.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The anaglyph post-process task.
 */

external fun createAnaglyphPostProcessTask(
    config: AnaglyphPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): AnaglyphPostProcessTask
