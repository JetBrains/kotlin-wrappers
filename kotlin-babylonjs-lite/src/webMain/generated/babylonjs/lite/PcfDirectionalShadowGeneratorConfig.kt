// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for a directional-light PCF shadow generator: map size, depth bias, darkness, and ortho projection bounds. */

@JsPlainObject
external interface PcfDirectionalShadowGeneratorConfig {
    var mapSize: Double?
    var bias: Double?
    var darkness: Double?
    var normalBias: Double?

    /** Ortho near plane. Default 1. */

    var orthoMinZ: Double?

    /** Ortho far plane. Default 10000. */

    var orthoMaxZ: Double?

    /** Force the shadow map to be regenerated every frame. Default false. */

    var forceRefreshEveryFrame: Boolean?
}
