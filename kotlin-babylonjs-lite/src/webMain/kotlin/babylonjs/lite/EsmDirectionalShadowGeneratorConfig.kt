// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for a directional-light ESM shadow generator: map size, depth scale, blur kernel, darkness, and ortho projection bounds. */

@JsPlainObject
external interface EsmDirectionalShadowGeneratorConfig {
    var mapSize: Double?
    var depthScale: Double?
    var bias: Double?

    /** Kernel blur sample region in pixels. Matches Babylon.js ShadowGenerator.blurKernel. Default 1. */

    var blurKernel: Double?
    var blurScale: Double?
    var darkness: Double?
    var frustumEdgeFalloff: Double?

    /** Ortho projection min Z — typically camera.nearPlane. Default 1. */

    var orthoMinZ: Double?

    /** Ortho projection max Z — typically camera.farPlane. Default 10000. */

    var orthoMaxZ: Double?

    /** Force the shadow map to be regenerated every frame. Default false. */

    var forceRefreshEveryFrame: Boolean?
}
