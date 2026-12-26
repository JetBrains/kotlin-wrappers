// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for building a single-axis position drag gizmo. */

@JsPlainObject
external interface AxisDragGizmoOptions {
    /** World-space drag axis (unit vector). */

    var dragAxis: Vec3

    /** Material color of the rendered arrow.  Defaults to grey. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Hover material colour (defaults to yellow). */

    var hoverColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Disabled-state material colour (defaults to grey, alpha 0.4). */

    var disableColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Multiplier applied to the rendered arrow's tube/cone thickness. */

    var thickness: Double?
}
