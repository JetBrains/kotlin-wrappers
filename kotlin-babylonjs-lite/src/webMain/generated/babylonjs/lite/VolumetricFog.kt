// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Editable fog medium, lighting and froxel resolution; the depth mapping and sampling profile are fixed at installation. */

@JsPlainObject
external interface VolumetricFog {
    var enabled: Boolean
    var density: Double
    var height: Double
    var heightFalloff: Double
    var maxDensity: Double
    var albedo: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var ambientRadiance: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var sun: DirectionalLight?

    /** Editable multiplier for directional radiance in the participating medium. */

    var sunRadianceScale: Double

    /** Toggle shadow-map attenuation of directional in-scattering without rebuilding GPU state. */

    var shadowsEnabled: Boolean
    var anisotropy: Double

    /** Range in the installed coordinate, capped by the camera frustum's far extent. */

    var maxDistance: Double

    /** Froxel tile size in pixels. Changing it or `depthSlices` stages a new grid and restarts temporal history on success. */

    var tileSize: Double
    var depthSlices: Double
    val depthMapping: VolumetricFogDepthMapping
    val rayDistanceSampling: Boolean
    val temporalReprojection: Boolean
    var temporalHistoryWeight: Double
}
