// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pointer-drag behavior shared by gizmos and driven by the per-canvas dispatcher. */

@JsPlainObject
external interface PointerDrag {
    val options: PointerDragOptions
    var enabled: Boolean

    /** Fired once when a pointer-down lands on one of `_colliders`. */

    var onDragStart: GizmoObservable<PointerDragStartEvent>

    /** Fired on every pointer-move while a drag is active. */

    var onDrag: GizmoObservable<PointerDragMoveEvent>

    /** Fired once when the pointer is released. */

    var onDragEnd: GizmoObservable<PointerDragEndEvent>

    /** Fired when the pointer hovers over one of `_colliders` (no button pressed).
     *  Used by gizmos to swap to a hover-coloured material before any drag.
     *  Always fires AFTER a previous `onHoverEnd` for a different drag, so the
     *  receiver doesn't need to track which collider is currently hovered. */

    var onHoverStart: GizmoObservable<js.void.Void>

    /** Fired when the pointer leaves a previously-hovered collider. */

    var onHoverEnd: GizmoObservable<js.void.Void>

    /** True while a drag is in progress. */

    var dragging: Boolean

    /** True while the pointer is hovering one of `_colliders` (no drag). */

    var hovering: Boolean
}
