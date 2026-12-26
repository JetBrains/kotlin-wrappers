// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One explicitly selected source; light/flags are fixed before registration. */

@JsPlainObject
external interface VolumetricFogLight {
    val light: VolumetricFogLightSource

    /** Mutable fog-only multiplier. Default 1. */

    var radianceScale: Double?

    /** Reuse an attached compatible map. Defaults to whether one is attached. */

    val shadows: Boolean?

    /** Ordinary linear-range/exponent or PBR physical distance/cone convention. Default standard. */

    val falloff: (String /* "standard" | "physical" */)?
}
