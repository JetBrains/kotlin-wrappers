// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Adds a `TextRenderable` to the scene. Added before `registerScene`, it is drawn from the first frame; added later,
 * it is drawn once its GPU state is built (`whenSceneBuildsComplete` waits for that). Adding a member again does
 * nothing. The scene releases the renderable's GPU buffers when the renderable is removed or the scene is disposed.
 */

external fun addTextRenderableToScene(scene: SceneContext, renderable: TextRenderable)
