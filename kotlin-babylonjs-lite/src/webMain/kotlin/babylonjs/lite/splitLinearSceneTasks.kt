// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Split the linear HDR rendering of an unregistered scene into opaque, after-opaque and transparent frame-graph tasks,
 * so that other tasks can run between them. The scene's default render task must render linear scene colour with a
 * shared image-processing task (`enableVolumetricFog` installs both); enable fog and its options first.
 * @param scene - The unregistered scene.
 * @param engine - The scene's engine.
 * @returns The scene target, the three scene tasks, the image-processing task and its presented source.
 */

external fun splitLinearSceneTasks(scene: SceneContext, engine: EngineContext): LinearSceneTasks
