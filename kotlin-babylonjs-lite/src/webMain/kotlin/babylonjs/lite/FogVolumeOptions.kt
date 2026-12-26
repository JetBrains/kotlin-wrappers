// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface FogVolumeOptions {
    var name: String?
    var shape: FogVolumeShape?
    var size: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var bounds: FogVolumeBounds?
    var space: (String /* "world" | "camera" */)?
    var enabled: Boolean?
    var density: Double
    var maxDensity: Double?
    var albedo: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
    var height: Double?
    var heightFalloff: Double?
    var edgeFade: Double?
    var densitySource: FogVolumeDensitySource?
    var densityMask: FogVolumeOptions_20?

    /** Default "additive". */

    var blendMode: FogVolumeBlendMode?

    /** Camera distances [start, end] over which the volume fades out. Default null (no fade). */

    var distanceFade: (js.array.Tuple2<JsNumber, JsNumber>)?
}
