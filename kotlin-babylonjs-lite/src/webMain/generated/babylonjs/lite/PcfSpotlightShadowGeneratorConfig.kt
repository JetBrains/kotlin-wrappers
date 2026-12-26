// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for a spot-light PCF shadow generator: map size, depth bias, darkness, and projection near/far planes. */

@JsPlainObject
external interface PcfSpotlightShadowGeneratorConfig {
    var mapSize: Double?
    var bias: Double?
    var darkness: Double?
    var normalBias: Double?

    /** Near plane for the shadow projection. Default: uses camera near (1). */

    var near: Double?

    /** Far plane for the shadow projection. Default: uses camera far or light range. */

    var far: Double?

    /** Force the shadow map to be regenerated every frame. Default false. */

    var forceRefreshEveryFrame: Boolean?
}
