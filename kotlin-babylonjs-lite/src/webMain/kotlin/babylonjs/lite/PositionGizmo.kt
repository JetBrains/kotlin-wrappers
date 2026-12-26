// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Composite translation gizmo made from X/Y/Z axis arrows and optional planar handles. */

@JsPlainObject
external interface PositionGizmo {
    val xGizmo: AxisDragGizmo
    val yGizmo: AxisDragGizmo
    val zGizmo: AxisDragGizmo
    val xPlaneGizmo: PlaneDragGizmo?
    val yPlaneGizmo: PlaneDragGizmo?
    val zPlaneGizmo: PlaneDragGizmo?
    var attachedNode: SceneNode?
}
