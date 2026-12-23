// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Transform the direction `(x, y, z)` by the upper 3x3 (rotation/scale, no translation) of the
 * column-major matrix `m`, writing the result into `out`. Mirrors Babylon.js
 * `Vector3.TransformNormalFromFloatsToRef`.
 */

external fun transformNormalToRef(
    x: Double,
    y: Double,
    z: Double,
    m: JsAny, /* Mat4 | Float32Array | Float64Array */
    `out`: Vec3,
)
