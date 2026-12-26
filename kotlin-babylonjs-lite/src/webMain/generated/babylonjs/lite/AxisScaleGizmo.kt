// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A cube or octahedron handle that scales its attached node from pointer drag distance. */

@JsPlainObject
external interface AxisScaleGizmo {
    val root: SceneNode
    val drag: PointerDrag
    val onScaleChanged: GizmoObservable<Vec3>
    var attachedNode: SceneNode?

    /** Local-coord mode: drag axis rotates with the attached node. */

    var useLocalCoordinates: Boolean
    val materials: GizmoMaterialSet
}
