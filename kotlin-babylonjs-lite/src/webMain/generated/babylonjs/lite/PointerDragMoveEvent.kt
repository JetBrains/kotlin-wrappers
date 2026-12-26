// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Event raised for each pointer move while a drag is active. */

@JsPlainObject
external interface PointerDragMoveEvent {
    /** World-space delta from the previous drag-plane point.  For axis-drag this
     *  is already projected onto the drag axis (parallel to axis). */

    var delta: Vec3

    /** Current world-space point on the drag plane (post-projection). */

    var dragPlanePoint: Vec3

    /** Signed scalar distance projected onto the drag axis since drag start
     *  (axis-drag mode); for plane mode this is `delta.length()`. */

    var dragDistance: Double

    /** World-space normal of the active drag plane. */

    var dragPlaneNormal: Vec3

    /** Pointer identifier associated with this drag. */

    var pointerId: Double
}
