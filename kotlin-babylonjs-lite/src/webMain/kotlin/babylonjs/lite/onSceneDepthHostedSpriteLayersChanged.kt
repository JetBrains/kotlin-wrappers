// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Subscribes to the scene's depth-hosted Sprite2D layer membership changes. The returned callback unsubscribes (idempotent). */

external fun onSceneDepthHostedSpriteLayersChanged(
    scene: SceneContext,
    listener: SceneRenderableChangeListener<Sprite2DLayer>,
): () -> Unit
