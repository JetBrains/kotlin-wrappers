// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Build a unit quaternion from the rotation part of a column-major 4×4 matrix,
 * matching Babylon.js `Quaternion.FromRotationMatrix`. The matrix's upper-left
 * 3×3 must be a pure rotation (orthonormal, no scale).
 * @param matrix - Column-major 4×4 rotation matrix.
 * @returns A new `{ x, y, z, w }` quaternion.
 */

external fun createQuatFromRotationMat4(matrix: Mat4): Quat
