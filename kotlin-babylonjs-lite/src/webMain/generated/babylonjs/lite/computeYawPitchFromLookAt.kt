// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Inverse of {@link computeLookAtFromYawPitch}: given a lookAt direction and centre,
 * recover the yaw/pitch that would produce it. Writes `[yaw, pitch]` into `result`.
 * `currentYaw` is used as a fallback when looking straight down/up (yaw undefined).
 */

external fun computeYawPitchFromLookAt(
    lookAt: Vec3,
    center: Vec3,
    currentYaw: Double,
    result: ComputeYawPitchFromLookAt,
): ComputeYawPitchFromLookAt_11
