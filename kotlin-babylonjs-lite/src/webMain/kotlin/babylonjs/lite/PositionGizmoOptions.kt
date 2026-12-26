// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the composite position gizmo. */

@JsPlainObject
external interface PositionGizmoOptions {
    /** When true, planar drag gizmos (XY/XZ/YZ) are created in addition to the
     *  3 axis arrows.  Default false — matches BJS where `planarGizmoEnabled`
     *  defaults to false and must be opted into. */

    var planarEnabled: Boolean?

    /** Tube thickness multiplier for the axis arrows. */

    var thickness: Double?
}
