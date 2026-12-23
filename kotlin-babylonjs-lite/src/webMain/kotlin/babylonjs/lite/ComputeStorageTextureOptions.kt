// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Advanced storage texture dimensions, format, access, and sampling options. */

external interface ComputeStorageTextureOptions {
    val width: Double
    val height: Double?
    val depthOrArrayLayers: Double?
    val viewDimension: ComputeStorageTextureViewDimension
    val format: web.gpu.GPUTextureFormat
    val access: (JsAny /* GPUStorageTextureAccess | ReadonlyKeyword GPUStorageTextureAccess[] */)?
    val sampled: Boolean?
    val sampler: (web.gpu.GPUSamplerDescriptor)?
    val mipMaps: Boolean?
    val label: String?
    val invertY: Boolean?
}
