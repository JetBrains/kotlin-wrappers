// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Independent medium data. Transforms follow the ordinary SceneNode contract. */

external interface FogVolume : SceneNode {
    var shape: FogVolumeShape
    var size: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var bounds: FogVolumeBounds?
    var space: String /* "world" | "camera" */
    var enabled: Boolean
    var density: Double
    var maxDensity: Double
    var albedo: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var height: Double
    var heightFalloff: Double
    var edgeFade: Double
    val densitySource: FogVolumeDensitySource?
    val densityMask: FogVolumeDensityMask?
    var blendMode: FogVolumeBlendMode
    var distanceFade: (js.array.Tuple2<JsNumber, JsNumber>)?
}
