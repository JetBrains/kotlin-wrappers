// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for Wronski-style frustum-aligned participating-media fog. */

@JsPlainObject
external interface VolumetricFogOptions {
    var density: Double
    var height: Double?
    var heightFalloff: Double?
    var maxDensity: Double?
    var albedo: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var ambientRadiance: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var sun: DirectionalLight?

    /** Multiplier for the sun's radiance in the participating medium. Default 1. */

    var sunRadianceScale: Double?

    /** Enable the sun shadow map in volumetric lighting when available. Default true. */

    var shadowsEnabled: Boolean?
    var anisotropy: Double?
    var tileSize: Double?
    var depthSlices: Double?
    var maxDistance: Double?

    /** Fixed slice distribution; defaults to a quadratic power curve. */

    var depthMapping: VolumetricFogDepthMapping?

    /** Use radial distance shells and center-stored optical-transfer reconstruction. Fixed at installation; default false. */

    var rayDistanceSampling: Boolean?

    /** Optional caller-owned density model; omitted for homogeneous/height fog. */

    var densitySource: VolumetricFogDensitySource?

    /** Allocate and run jittered temporal reprojection. Fixed at installation; default false. */

    var temporalReprojection: Boolean?

    /** Previous-frame contribution after validation/clamping, in [0, 0.99]. Default 0.9. */

    var temporalHistoryWeight: Double?
}
