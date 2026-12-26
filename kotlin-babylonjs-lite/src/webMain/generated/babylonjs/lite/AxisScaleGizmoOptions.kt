// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for building a single-axis or uniform scale gizmo handle. */

@JsPlainObject
external interface AxisScaleGizmoOptions {
    /** World-space drag axis (unit vector). Scaling is applied to the attached
     *  node's local `scaling` components proportional to each axis component. */

    var dragAxis: Vec3
    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var hoverColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var disableColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Tube thickness multiplier (visible only; collider gets +4). */

    var thickness: Double?

    /** Optional multiplier on the per-frame drag strength. Default 1. */

    var sensitivity: Double?

    /** When true, scale uniformly on all 3 axes (matches BJS uniformScaling). */

    var uniformScaling: Boolean?
}
