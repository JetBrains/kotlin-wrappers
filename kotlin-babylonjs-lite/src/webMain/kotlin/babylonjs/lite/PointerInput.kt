// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Primary pointer state; read it in your frame callback, then reset its deltas. */

@JsPlainObject
external interface PointerInput {
    /** Element-local CSS pixel coordinates, not drawing-buffer coordinates. */

    var x: Double

    /** Element-local CSS pixel coordinate. */

    var y: Double

    /** Accumulated horizontal client motion, or movementX while pointer-locked. */

    var deltaX: Double

    /** Accumulated vertical client motion, or movementY while pointer-locked. */

    var deltaY: Double

    /** Raw wheel deltas for the latest contiguous deltaMode batch. */

    var wheelX: Double

    /** Raw wheel delta in the units identified by wheelDeltaMode. */

    var wheelY: Double

    /** Raw wheel delta in the units identified by wheelDeltaMode. */

    var wheelZ: Double

    /** DOM wheel units: 0 pixels, 1 lines, 2 pages. */

    var wheelDeltaMode: Double

    /** DOM held-button mask: primary 1, secondary 2, auxiliary 4. */

    var buttons: Double

    /** Last observed primary pointer, or null after cancellation/focus loss. */

    var pointerId: Double?

    /** Last pointer's DOM type, or empty after cancellation/focus loss. */

    var pointerType: String
}
