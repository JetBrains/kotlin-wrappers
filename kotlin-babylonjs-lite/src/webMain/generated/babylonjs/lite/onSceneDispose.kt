// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Register a callback to run when `disposeScene` is called. Used to tie
 *  user-owned resources to the scene's lifetime. The returned callback removes
 *  only this registration and is idempotent. */

external fun onSceneDispose(scene: SceneContext, callback: () -> Unit): () -> Unit
