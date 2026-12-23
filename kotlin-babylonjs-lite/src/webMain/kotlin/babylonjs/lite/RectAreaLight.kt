// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A single-sided rectangular emitter, shining along its SceneNode's local -Z axis. */

external interface RectAreaLight : LightBase {
    /** Local width. World scaling is applied independently. */

    var width: Double

    /** Local height. World scaling is applied independently. */

    var height: Double
    var diffuse: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var specular: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Direct intensity multiplier, without photometric conversion. */

    var intensity: Double

    /** Preprocessed emitter image, or null for solid emission. Changes require a scene lighting rebuild. */

    var emissionTexture: Texture2D?
}
