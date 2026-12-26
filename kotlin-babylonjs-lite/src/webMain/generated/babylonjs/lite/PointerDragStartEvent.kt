// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Event raised when a pointer drag begins on one of the registered colliders. */

@JsPlainObject
external interface PointerDragStartEvent {
    /** World-space point where the ray intersected the drag plane on drag start. */

    var dragPlanePoint: Vec3

    /** World-space normal used by the drag plane on drag start. */

    var dragPlaneNormal: Vec3

    /** GPU pick metadata from the pointer-down that initiated the drag. */

    var pickInfo: PickingInfo

    /** Pointer identifier associated with this drag. */

    var pointerId: Double

    /** Browser pointer event that triggered drag start. */

    var pointerEvent: web.pointer.PointerEvent
}
