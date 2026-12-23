// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Transform the point `(x, y, z)` by the column-major 4x4 matrix `m` (including the perspective divide),
 * writing the world-space result into `out`. Mirrors Babylon.js `Vector3.TransformCoordinatesFromFloatsToRef`.
 */

external fun transformCoordinatesToRef(
    x: Double,
    y: Double,
    z: Double,
    m: JsAny, /* Mat4 | Float32Array | Float64Array */
    `out`: Vec3,
)
