// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createClusteredPointLight}. */

@JsPlainObject
external interface ClusteredPointLightOptions {
    /** World-space position `[x, y, z]`. */

    var position: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Diffuse colour `[r, g, b]` in linear space. */

    var diffuse: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Falloff range in world units. Default `1`. */

    var range: Double?

    /** Light intensity multiplier. Default `1`. */

    var intensity: Double?
}
