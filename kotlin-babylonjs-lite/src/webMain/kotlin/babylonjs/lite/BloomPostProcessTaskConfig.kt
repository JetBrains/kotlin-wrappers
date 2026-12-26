// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createBloomPostProcessTask`: highlight `threshold`/`exposure`, blur `kernel`, merge `weight`, and `bloomScale`. */

@JsPlainObject
external interface BloomPostProcessTaskConfig : PostProcessTaskSettings {
    var weight: Double?
    var kernel: Double?
    var threshold: Double?
    var exposure: Double?
    var bloomScale: Double?
}
