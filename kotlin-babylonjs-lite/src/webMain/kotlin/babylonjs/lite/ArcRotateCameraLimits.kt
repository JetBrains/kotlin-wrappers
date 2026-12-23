// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Orbit limits for an {@link ArcRotateCamera}. Omit a field to leave that bound
 *  unbounded; pass an explicit `undefined` to clear a previously-set bound. */

external interface ArcRotateCameraLimits {
    /** Minimum alpha (orbit) angle, radians. */

    var lowerAlphaLimit: Double?

    /** Maximum alpha (orbit) angle, radians. */

    var upperAlphaLimit: Double?

    /** Minimum beta (elevation) angle, radians. */

    var lowerBetaLimit: Double?

    /** Maximum beta (elevation) angle, radians. */

    var upperBetaLimit: Double?

    /** Minimum radius (closest zoom). */

    var lowerRadiusLimit: Double?

    /** Maximum radius (farthest zoom). */

    var upperRadiusLimit: Double?
}
