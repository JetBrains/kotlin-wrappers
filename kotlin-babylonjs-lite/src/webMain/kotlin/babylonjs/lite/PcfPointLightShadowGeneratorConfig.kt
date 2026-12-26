// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for a point-light PCF shadow generator: per-face map size, depth bias, darkness, and projection near/far planes. */

@JsPlainObject
external interface PcfPointLightShadowGeneratorConfig {
    /** Size in texels of each of the six cube-face shadow maps. Default 512. */

    var mapSize: Double?

    /** Depth bias, in the same units as the spot-light PCF bias. Default 0.00005. */

    var bias: Double?

    /** Shadow darkness: 0 is fully dark, 1 is unshadowed. Default 0. */

    var darkness: Double?

    /** Shadow filtering: "low" takes one hardware 2×2 PCF tap (fastest, hardest edges), "medium" 4 taps over a 3×3
     *  kernel, "high" 9 taps over a 5×5 kernel (softest edges, same filter as the spot and directional PCF generators).
     *  Like Babylon.js's `filteringQuality`. Default "high". */

    var filteringQuality: (String /* "low" | "medium" | "high" */)?

    /** Near plane of the face projections. Casters closer to the light than this cast no shadow. Default 1. */

    var near: Double?

    /** Far plane of the face projections. Default: the light's range, or 10000 when the range is unbounded. */

    var far: Double?

    /** Force the shadow map to be regenerated every frame. Default false. */

    var forceRefreshEveryFrame: Boolean?
}
