// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Storage texture with stable identity until explicit or engine disposal. */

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
