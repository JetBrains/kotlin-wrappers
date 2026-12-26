// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Set the scene clip plane and register its scene-uniform contributor.
 *
 * The clip plane is opt-in: importing `setClipPlane` is what pulls the clip-plane
 * UBO writer into the bundle, keeping those bytes out of scenes that never clip.
 *
 * @param scene - The scene to configure.
 * @param plane - The clip plane as `[a, b, c, d]` coefficients of `a·x + b·y + c·z + d`.
 */

external fun setClipPlane(scene: SceneContext, plane: ClipPlane)
