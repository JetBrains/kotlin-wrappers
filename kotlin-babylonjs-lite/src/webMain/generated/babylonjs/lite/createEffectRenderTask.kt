// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a frame-graph task that draws an effect as a fullscreen pass into `config.target`.
 * @param config - The effect, target, and clear settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The render task to add to a frame graph.
 */

external fun createEffectRenderTask(
    config: EffectRenderTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): EffectRenderTask
