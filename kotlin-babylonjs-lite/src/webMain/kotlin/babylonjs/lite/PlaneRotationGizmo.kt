// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A torus-shaped gizmo that rotates its attached node around a plane normal. */

@JsPlainObject
external interface PlaneRotationGizmo {
    val root: SceneNode
    val drag: PointerDrag
    val onRotationChanged: GizmoObservable<js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>>
    var attachedNode: SceneNode?

    /** Local-coord mode: plane normal rotates with the attached node. */

    var useLocalCoordinates: Boolean
    val materials: GizmoMaterialSet

    /** ShaderMaterial driving the rotation-sector camembert visual.  Exposed so
     *  callers can change the colour at runtime. */

    val rotationDisplayMaterial: ShaderMaterial
}
