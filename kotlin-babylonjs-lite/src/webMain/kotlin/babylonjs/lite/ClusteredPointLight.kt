// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * A single point light stored inside a {@link ClusteredLightContainer}. Plain
 * data — created via {@link createClusteredPointLight} and mutated in place.
 */

@JsPlainObject
external interface ClusteredPointLight {
    /** World-space position `[x, y, z]`. */

    var position: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Diffuse colour `[r, g, b]` in linear space. */

    var diffuse: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Falloff range in world units. */

    var range: Double

    /** Light intensity multiplier. */

    var intensity: Double
}
