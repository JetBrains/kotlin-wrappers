// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Atmospheric parameters used to generate and update a procedural sky environment. */

@JsPlainObject
external interface ProceduralSkyEnvironmentOptions {
    /** Normalized world-space direction from the scene toward the sun. */

    val sunDirection: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Sky luminance/exposure control. */

    val luminance: Double

    /** Atmospheric aerosol density. */

    val turbidity: Double

    /** Rayleigh scattering strength. */

    val rayleigh: Double

    /** Mie scattering strength. */

    val mieCoefficient: Double

    /** Mie phase-function directionality. */

    val mieDirectionalG: Double
}
