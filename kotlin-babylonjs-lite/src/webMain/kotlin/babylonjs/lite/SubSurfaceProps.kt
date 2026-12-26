// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Subsurface configuration. Nested sub-features — presence = enabled. */

@JsPlainObject
external interface SubSurfaceProps {
    /** Translucency: light passing through thin surfaces. */

    var translucency: TranslucencyProps?

    /** Scattering: screen-space subsurface scattering (PrePass). Reserved — not yet implemented. */

    var scattering: ScatteringProps?

    /** Thickness: per-texel thickness for transmittance. */

    var thickness: ThicknessProps?

    /** Tint: absorption tint color for transmittance. */

    var tint: TintProps?

    /** Refraction: physical light transmission through the surface
     *  (KHR_materials_transmission + _volume + _ior). Presence enables it.
     *  Requires the frame graph to produce a transmission refraction texture. */

    var refraction: RefractionProps?
}
