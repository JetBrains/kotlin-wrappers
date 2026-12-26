// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Interactive bounding-box gizmo that can translate, rotate, and scale an attached node. */

@JsPlainObject
external interface BoundingBoxGizmo {
    val root: SceneNode

    /** Currently attached node — set via `attachBoundingBoxGizmoToNode`. */

    var attachedNode: SceneNode?

    /** Fires when any drag (scale / rotate / translate) updates the attached node. */

    val onChanged: GizmoObservable<js.void.Void>

    /** Material used to render all gizmo geometry. */

    val material: StandardMaterialProps
}
