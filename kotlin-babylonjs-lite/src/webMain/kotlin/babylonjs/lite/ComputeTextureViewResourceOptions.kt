// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for adapting a non-default sampled texture view to compute. */

@JsPlainObject
external interface ComputeTextureViewResourceOptions {
    val viewDimension: web.gpu.GPUTextureViewDimension
    val sampleType: ComputeTextureSampleType?
    val multisampled: Boolean?
}
