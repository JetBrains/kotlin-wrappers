// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a post-process task that isolates bright highlights above a luminance threshold (used as the first stage of bloom).
 * @param config - Threshold/exposure parameters and source/target settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The extract-highlights post-process task.
 */

external fun createExtractHighlightsPostProcessTask(
    config: ExtractHighlightsPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): ExtractHighlightsPostProcessTask
