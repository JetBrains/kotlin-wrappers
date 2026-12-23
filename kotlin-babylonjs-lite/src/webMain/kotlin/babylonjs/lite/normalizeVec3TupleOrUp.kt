// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Normalizes the vector `(x, y, z)` to unit length.
 * @param x - X component.
 * @param y - Y component.
 * @param z - Z component.
 * @param epsilon - Length threshold below which the vector is treated as degenerate.
 * @returns The unit-length vector, or `[0, 1, 0]` if the input length is at or below `epsilon`.
 */

external fun normalizeVec3TupleOrUp(x: Double, y: Double, z: Double, epsilon: Double? = definedExternally): Vec3Tuple
