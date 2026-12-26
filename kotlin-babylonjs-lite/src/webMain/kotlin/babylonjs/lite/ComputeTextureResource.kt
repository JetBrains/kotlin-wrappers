// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Validated sampled 2D texture resource for compute bindings. */

@JsPlainObject
external interface ComputeTextureResource {
    val texture: Texture2D
    val sampleType: ComputeTextureSampleType
    val multisampled: Boolean
    val viewDimension: web.gpu.GPUTextureViewDimension
}
