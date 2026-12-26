// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Destination pose for {@link interpolateArcRotateCamera}. Every field is
 * optional; an omitted (or `NaN`) field keeps the camera's current value for that
 * channel, so you can interpolate only the radius, only the target, and so on.
 * `target` is copied, not retained, so the caller may reuse the vector afterwards.
 */

@JsPlainObject
external interface ArcRotateInterpolationGoal {
    /** Goal orbit angle (radians). Interpolated along the shortest arc. */

    var alpha: Double?

    /** Goal elevation angle (radians). Interpolated along the shortest arc. */

    var beta: Double?

    /** Goal distance from target. */

    var radius: Double?

    /** Goal orbit target point (copied). */

    var target: Vec3?
}
