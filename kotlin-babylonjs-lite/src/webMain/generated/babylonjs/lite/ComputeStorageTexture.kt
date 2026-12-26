// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Storage texture with stable identity until explicit or engine disposal. */

@JsPlainObject
external interface ComputeStorageTexture {
    val width: Double
    val height: Double
    val depthOrArrayLayers: Double
    val viewDimension: ComputeStorageTextureViewDimension
    val format: web.gpu.GPUTextureFormat
    val accesses: js.array.ReadonlyArray<web.gpu.GPUStorageTextureAccess>
    val sampledTexture: Texture2D?
    val computeTexture: ComputeTextureResource?
    val computeSampler: ComputeSampler?
}
