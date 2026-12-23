// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a frame-graph task that draws a uniform-only effect as a fullscreen pass into `config.target`.
 * @param config - The effect, target, and clear settings.
 * @param engine - The owning engine.
 * @param scene - Optional owning scene. Omit for scene-less standalone frame graphs.
 * @returns The render task to add to a frame graph.
 */

external fun createUniformEffectRenderTask(
    config: UniformEffectRenderTaskConfig,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): UniformEffectRenderTask
