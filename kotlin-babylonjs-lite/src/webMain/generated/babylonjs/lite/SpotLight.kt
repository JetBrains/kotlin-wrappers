// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external interface SpotLight : LightBase {
    val direction: ObservableVec3

    /** Full cone angle in radians. */

    var angle: Double

    /** Falloff exponent — higher = sharper spotlight. */

    var exponent: Double
    var diffuse: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var specular: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var intensity: Double
    var range: Double
}
