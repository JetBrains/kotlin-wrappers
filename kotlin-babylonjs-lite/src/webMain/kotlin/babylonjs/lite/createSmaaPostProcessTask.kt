// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create an SMAA (Subpixel Morphological Anti-Aliasing) post-process task.
 *
 * @param config - Source/target textures plus the edge threshold and search length.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The SMAA task. Add it at the end of the frame-graph chain, after tone mapping.
 */

external fun createSmaaPostProcessTask(
    config: SmaaPostProcessTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): SmaaPostProcessTask
