// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the interactive bounding-box gizmo. */

@JsPlainObject
external interface BoundingBoxGizmoOptions {
    /** RGB colour for the wireframe + handle materials. Defaults to grey. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Edge wireframe thickness (world units before scaling). Default 0.06. */

    var edgeThickness: Double?

    /** Side length of the 8 corner scale boxes (world units). Default 0.18. */

    var scaleBoxSize: Double?

    /** Length of the 12 elongated edge rotation anchors (world units). Default
     *  0.16; thickness is length/4 (BJS 1.6:0.4 ratio). */

    var rotationAnchorSize: Double?
}
