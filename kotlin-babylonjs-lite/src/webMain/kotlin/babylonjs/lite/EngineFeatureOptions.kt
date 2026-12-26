// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Engine options that explicitly require additional WebGPU device features. */

@JsPlainObject
external interface EngineFeatureOptions : EngineOptions {
    val requiredFeatures: js.array.ReadonlyArray<web.gpu.GPUFeatureName>
}
