// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Composite scale gizmo made from X/Y/Z axis handles and a central uniform handle. */

@JsPlainObject
external interface ScaleGizmo {
    val xGizmo: AxisScaleGizmo
    val yGizmo: AxisScaleGizmo
    val zGizmo: AxisScaleGizmo

    /** Central uniform-scale gizmo (single arrow with uniformScaling = true). */

    val uniformScaleGizmo: AxisScaleGizmo
    var attachedNode: SceneNode?
}
