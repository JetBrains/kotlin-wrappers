// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface TextureMetadata {
    val kind: String /* "2d" | "2d-array" | "3d" | "cube" */
    val name: String?
    val origin: (String /* "url-raster" | "solid" | "pixels" | "external-image" | "render-target" | "dynamic" | "html" | "sampled-depth" */)?
    val width: Double?
    val height: Double?
    val layers: Double?
    val depth: Double?
    val format: String?
    val mipLevelCount: Double?
    val sampleType: (String /* "float" | "unfilterable-float" | "depth" | "sint" | "uint" */)?
    val colorSpace: (String /* "linear" | "srgb" */)?
    val invertY: Boolean?
    val sampler: TextureSamplerMetadata?
    val capabilities: TextureCapabilities
}
