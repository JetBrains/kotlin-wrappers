// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Adds a depth-hosted Sprite2D layer to the scene so it is drawn, depth-tested against scene geometry. Added before
 * `registerScene`, it is drawn from the first frame; added later, once its GPU state is built
 * (`whenSceneBuildsComplete` waits for that). Adding a member again does nothing. Pure HUD layers
 * (`depth: "none"`) are rendered by `createSpriteRenderer + registerSpriteRenderer` instead.
 */

external fun addDepthHostedSpriteLayerToScene(scene: SceneContext, layer: Sprite2DLayer)
