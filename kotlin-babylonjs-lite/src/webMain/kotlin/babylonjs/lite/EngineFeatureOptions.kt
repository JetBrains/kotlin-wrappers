// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Engine options that explicitly require additional WebGPU device features. */

external interface EngineFeatureOptions : EngineOptions {
    val requiredFeatures: js.array.ReadonlyArray<web.gpu.GPUFeatureName>
}
