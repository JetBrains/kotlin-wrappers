// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Event raised when the active pointer drag is released or cancelled. */

@JsPlainObject
external interface PointerDragEndEvent {
    /** Last world-space point reported for the drag. */

    var dragPlanePoint: Vec3

    /** Pointer identifier associated with this drag. */

    var pointerId: Double
    var pointerEvent: (web.pointer.PointerEvent)?
}
