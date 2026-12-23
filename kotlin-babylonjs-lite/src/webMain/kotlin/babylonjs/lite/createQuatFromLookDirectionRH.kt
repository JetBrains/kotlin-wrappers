// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Build a unit quaternion that orients local +Z onto `forward` and local +Y onto
 * `up`, using a right-handed basis (`right = up × forward`). Matches Babylon.js
 * `Quaternion.FromLookDirectionRH`.
 * @param forward - Desired forward direction (should be normalized).
 * @param up - Desired up direction (should be normalized and not parallel to `forward`).
 * @returns A new `{ x, y, z, w }` quaternion.
 */

external fun createQuatFromLookDirectionRH(forward: Vec3, up: Vec3): Quat
