// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Native scene-output ambient-occlusion controller used by API adapters. */

@JsPlainObject
external interface SceneSsaoPipeline {
    val name: String
    var camera: Camera
    var resolutionScale: Double
    var radius: Double
    var intensity: Double
    var base: Double
    var fadeEnd: Double
    val attached: Boolean
}
