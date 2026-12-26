// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Camera that orbits a spherical planet centred at the world origin (Babylon.js `GeospatialCamera`).
 *
 *  Orientation is fully described by `center` (the anchored point on the globe in
 *  ECEF coordinates), `yaw`, `pitch`, and `radius`. Setting any of these
 *  recomputes the derived `position` / `upVector` and the view matrix.
 *
 *  Pure state — behaviour is provided by standalone functions
 *  ({@link setGeospatialOrientation}, `attachGeospatialControls`,
 *  `flyGeospatialCameraToAsync`). The camera never references the scene. */

@JsPlainObject
external interface GeospatialCamera : Camera, IWorldMatrixProvider, IParentable {
    /** The anchored point on the globe (ECEF). Assigning re-orbits around the new centre. */

    var center: Vec3

    /** Yaw about the geocentric up axis. Wrapped to [-π, π). 0 = north, π/2 = east. */

    var yaw: Double

    /** Pitch from looking straight down (0) to the horizon (π/2). Wrapped to [-π, π). */

    var pitch: Double

    /** Distance from the camera to its centre point (distinct from `planetRadius`). */

    var radius: Double

    /** Limits governing yaw/pitch/radius clamping. Mutable; clamping applies on the next orientation change. */

    var limits: GeospatialLimits

    /** Derived world-space eye position. Read-only — driven by center/yaw/pitch/radius. */

    val position: Vec3

    /** Derived camera up vector. Read-only. */

    val upVector: Vec3
}
