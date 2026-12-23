// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Scales axis-aligned bounds around `center`, preserving their per-axis shape.
 */

external fun <TMin : Vec3, TMax : Vec3> scaleBoundsFromCenterToRef(
    minimum: Vec3,
    maximum: Vec3,
    center: Vec3,
    factor: Double,
    resultMinimum: TMin,
    resultMaximum: TMax,
)
