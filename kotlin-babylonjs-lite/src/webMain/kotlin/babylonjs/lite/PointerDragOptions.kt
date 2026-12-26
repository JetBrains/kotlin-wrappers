// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for converting pointer movement into world-space drag deltas. */

@JsPlainObject
external interface PointerDragOptions {
    /** Drag along a single world-space axis (unit vector). Mutually exclusive
     *  with `dragPlaneNormal`. */

    var dragAxis: Vec3?

    /** Drag inside a plane defined by this world-space normal.  Mutually
     *  exclusive with `dragAxis`. */

    var dragPlaneNormal: Vec3?

    /** Whether to refresh the active drag plane while dragging. Defaults to true. */

    var updateDragPlane: Boolean?

    /** When false, the dispatcher fires events but doesn't move the picked
     *  mesh.  Gizmos always set this to false and apply transforms to their
     *  attached node themselves. */

    var moveAttached: Boolean?

    /** Optional override for the drag-plane anchor point (plane mode only).
     *  When it returns a point, the camera-facing drag plane passes through that
     *  point instead of the picked surface point, so the screen→world scale is
     *  taken at that depth.  The BoundingBoxGizmo body drag anchors at the
     *  bounding-box CENTRE (matching BJS, whose body `_dragMesh` sits at the box
     *  centroid) so the translation scale doesn't depend on where the press
     *  landed on the (inset, camera-facing) body surface. */

    var getPlanePoint: (() -> Vec3)?
}
