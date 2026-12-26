// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * A single spot light stored inside a {@link ClusteredLightContainer}. Plain
 * data — created via {@link createClusteredSpotLight} and mutated in place.
 *
 * The cone uses Babylon.js' glTF directional falloff, so the whole cone is a
 * smooth ramp and there is no separate inner angle or exponent.
 */

@JsPlainObject
external interface ClusteredSpotLight : ClusteredPointLight {
    /** World-space direction the cone points along; normalised on upload. */

    var direction: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Full cone angle in radians, clamped to `[0, Math.PI]` on upload. */

    var angle: Double
}
