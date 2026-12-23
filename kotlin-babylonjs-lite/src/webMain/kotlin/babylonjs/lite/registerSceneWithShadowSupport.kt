// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Register a scene with the engine and install the scene-owned shadow frame-graph task.
 * Use only for scenes that generate shadow maps. Like {@link registerScene}, the scene
 * is attached to `scene.surface` (and its owning engine is `scene.surface.engine`).
 */

external fun registerSceneWithShadowSupport(scene: SceneContext): js.promise.Promise<js.void.Void>
