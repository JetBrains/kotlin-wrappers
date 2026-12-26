// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pitch/yaw/radius bounds for a {@link GeospatialCamera}.
 *
 *  Pure state, mirroring Babylon.js `GeospatialLimits`. Behaviour
 *  ({@link getEffectivePitchMax}, {@link clampZoomDistance}) lives in
 *  standalone functions so unused limit logic is tree-shaken.
 *
 *  All angles are in radians. Pitch is measured from "looking straight down at
 *  the planet centre" (0) to "looking at the horizon" (π/2). */

@JsPlainObject
external interface GeospatialLimits {
    /** Radius of the planet — used for altitude/radius conversions. */

    var planetRadius: Double

    /** Minimum camera distance from its centre point (closest zoom). Default 10. */

    var radiusMin: Double

    /** Maximum camera distance from its centre point (farthest zoom). Default `planetRadius * 4`. */

    var radiusMax: Double

    /** Minimum pitch angle (≈0 = looking straight down at the planet). */

    var pitchMin: Double

    /** Maximum pitch angle (π/2 = looking at the horizon). */

    var pitchMax: Double

    /**
     * Controls how pitch is disabled as the camera zooms out.
     * `x` = radius scale at which full pitch is allowed (e.g. 2 ⇒ 2·planetRadius),
     * `y` = radius scale at which pitch is fully disabled (forced to `pitchMin`).
     * `null` disables this feature (full pitch at every radius).
     */

    var pitchDisabledRadiusScale: GeospatialLimits_22?

    /** Minimum yaw angle (rotation about the geocentric up axis). Default -Infinity. */

    var yawMin: Double

    /** Maximum yaw angle. Default +Infinity. */

    var yawMax: Double
}
