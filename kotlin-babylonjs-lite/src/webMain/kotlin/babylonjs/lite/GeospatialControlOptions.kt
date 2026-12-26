// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link attachGeospatialControls}. */

@JsPlainObject
external interface GeospatialControlOptions {
    /** When true, zooming moves toward the point under the cursor; otherwise along the look vector. Default true. */

    var zoomToCursor: Boolean?

    /** Enable simple sphere collision so the camera cannot dip below the surface. Default false. */

    var checkCollisions: Boolean?

    /** Duration (ms) of the fly-to animation triggered by a primary-pointer double tap. Default 1000. */

    var doubleTapAnimationDurationMs: Double?

    /**
     * Optional easing applied to the double-tap fly-to animation (normalized progress `g` ∈ [0,1]).
     * A single function instance can be created once and reused across double taps. Default null
     * (uses the fly module's cubic ease-in-out).
     */

    var doubleTapEasingFunction: ((g: Double) -> Double)?
}
