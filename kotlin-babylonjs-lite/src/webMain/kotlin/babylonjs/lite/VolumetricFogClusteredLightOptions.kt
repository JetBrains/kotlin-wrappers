// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Fog-only controls for a scene's existing unshadowed clustered lights. */

@JsPlainObject
external interface VolumetricFogClusteredLightOptions {
    /** Mutable incident-radiance multiplier; does not change surface lighting. Default 1. */

    var radianceScale: Double?

    /** Fixed distance attenuation: surface-matching glTF or bounded linear range. Default gltf. */

    val falloff: (String /* "gltf" | "standard" */)?
}
