// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A delta to apply via {@link setGeospatialOrientation}; omitted fields keep their current value. */

@JsPlainObject
external interface GeospatialOrientation {
    /** Yaw in radians (0 = north, π/2 = east). */

    var yaw: Double?

    /** Pitch in radians (0 = looking straight down at the planet centre, π/2 = horizon). */

    var pitch: Double?

    /** Distance from the camera to its centre point. */

    var radius: Double?

    /** Anchor point on the globe (ECEF) that the camera orbits. */

    var center: Vec3?
}
