// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Subscribe to committed scene-membership changes.
 *
 * Recursive add/remove operations publish after the outermost mutation completes. Listener
 * failures do not prevent later listeners or reentrant changes from running. The returned
 * callback removes only this registration and is idempotent. */

external fun onSceneChange(scene: SceneContext, listener: SceneChangeListener): () -> Unit
