// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Subscribes to the scene's text-renderable membership changes. The returned callback unsubscribes (idempotent). */

external fun onSceneTextRenderablesChanged(
    scene: SceneContext,
    listener: SceneRenderableChangeListener<TextRenderable>,
): () -> Unit
