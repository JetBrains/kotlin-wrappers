// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A square planar gizmo that translates its attached node within a drag plane. */

external interface PlaneDragGizmo {
    val root: SceneNode
    val drag: PointerDrag
    val onPositionChanged: GizmoObservable<Vec3>
    var attachedNode: SceneNode?

    /** When true, the plane normal rotates with the attached node each frame
     *  (local-coord mode). When false, the normal stays world-aligned. */

    var useLocalCoordinates: Boolean
    val materials: GizmoMaterialSet
}
