// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Tuning for {@link interpolateArcRotateCamera}.
 */

@JsPlainObject
external interface ArcRotateInterpolationOptions {
    /**
     * Exponential smoothing time constant passed to {@link expDampFactor}. Smaller
     * is snappier, larger is slower. Defaults to `0.1` to match core ArcRotateCamera.
     */

    var interpolationFactor: Double?
}
