// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Scattering sub-feature. Presence enables screen-space subsurface scattering.
 *  NOTE: PrePass/SSS pipeline is not yet implemented — this type is reserved. */

@JsPlainObject
external interface ScatteringProps {
    /** Per-channel scattering diffusion distance. */

    var diffusionDistance: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** World-space scale factor for the diffusion kernel. Default 1.0. */

    var metersPerUnit: Double?
}
