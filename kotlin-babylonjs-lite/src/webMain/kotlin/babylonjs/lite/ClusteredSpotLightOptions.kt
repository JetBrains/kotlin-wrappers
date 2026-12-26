// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createClusteredSpotLight}. */

@JsPlainObject
external interface ClusteredSpotLightOptions : ClusteredPointLightOptions {
    /** World-space direction the cone points along. */

    var direction: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Full cone angle in radians, clamped to `[0, Math.PI]` on upload. Default `Math.PI / 2`. */

    var angle: Double?
}
