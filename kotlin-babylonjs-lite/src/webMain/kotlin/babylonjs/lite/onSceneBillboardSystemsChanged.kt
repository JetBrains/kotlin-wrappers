// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Subscribes to the scene's billboard sprite system membership changes. The returned callback unsubscribes (idempotent). */

external fun onSceneBillboardSystemsChanged(
    scene: SceneContext,
    listener: SceneRenderableChangeListener<BillboardSpriteSystem<BillboardOrientation>>,
): () -> Unit
