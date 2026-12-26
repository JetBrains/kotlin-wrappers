// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for building a rotation ring constrained to a single plane. */

@JsPlainObject
external interface PlaneRotationGizmoOptions {
    /** World-space rotation plane normal (unit vector). */

    var planeNormal: Vec3
    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var hoverColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var disableColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Torus tessellation.  Default 32 (matches BJS). */

    var tessellation: Double?

    /** Tube thickness multiplier.  Default 1. */

    var thickness: Double?

    /** Colour of the rotation "camembert" sector visual shown while dragging.
     *  Defaults to the hover colour. */

    var rotationColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
}
