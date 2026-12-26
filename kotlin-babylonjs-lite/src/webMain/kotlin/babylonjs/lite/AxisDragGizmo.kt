// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single arrow-shaped gizmo that translates its attached node along one axis. */

@JsPlainObject
external interface AxisDragGizmo {
    /** The root node — gizmo follows its `attachedNode` by copying world translation. */

    val root: SceneNode

    /** Drag behaviour driving the pointer interaction. */

    val drag: PointerDrag

    /** Fired whenever a drag delta is applied to the attached node. */

    val onPositionChanged: GizmoObservable<Vec3>

    /** Currently attached node — set via `attachAxisDragGizmoToNode`. */

    var attachedNode: SceneNode?

    /** When true, the gizmo's drag axis is rotated each frame by the attached
     *  node's world rotation (local-coord mode).  When false (default), the
     *  drag axis stays world-aligned.  Mirrors BJS
     *  `updateGizmoRotationToMatchAttachedMesh`. */

    var useLocalCoordinates: Boolean

    /** Material triplet (colored / hover / disabled).  Hover state is updated
     *  automatically during pointer-down on the collider. */

    val materials: GizmoMaterialSet
}
