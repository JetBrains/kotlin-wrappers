// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link flyGeospatialCameraToAsync}. Omitted target fields keep their current value. */

@JsPlainObject
external interface GeospatialFlyOptions {
    /** Target yaw (radians). Shortest angular path is taken. */

    var yaw: Double?

    /** Target pitch (radians). */

    var pitch: Double?

    /** Target radius. */

    var radius: Double?

    /** Target centre (ECEF). Animated along a great-circle (slerp). */

    var center: Vec3?

    /** Flight duration in ms. Default 1000. */

    var durationMs: Double?

    /** Parabolic "hop" height scale for the centre animation (0 = none). */

    var centerHopScale: Double?

    /** Easing applied to the normalized progress `g` ∈ [0,1]. Default cubic ease-in-out. */

    var ease: ((g: Double) -> Double)?
}
