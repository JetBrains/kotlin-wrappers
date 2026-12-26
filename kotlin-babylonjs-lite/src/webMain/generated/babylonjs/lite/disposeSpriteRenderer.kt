// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Destroy all GPU resources owned by the renderer, unregister it from the engine, and clear `layers`.
 * Idempotent. To tie disposal to a scene, call
 * `onSceneDispose(scene, () => disposeSpriteRenderer(sr))` after `registerSpriteRenderer` —
 * see the `SpriteRenderer` doc-comment.
 */

external fun disposeSpriteRenderer(sr: SpriteRenderer)
