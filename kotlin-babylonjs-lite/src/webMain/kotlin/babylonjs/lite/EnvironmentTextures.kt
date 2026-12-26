// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** GPU-resident environment textures. */

@JsPlainObject
external interface EnvironmentTextures {
    var specularCube: web.gpu.GPUTexture
    var specularCubeView: web.gpu.GPUTextureView
    var brdfLut: web.gpu.GPUTexture
    var brdfLutView: web.gpu.GPUTextureView
    var cubeSampler: web.gpu.GPUSampler
    var brdfSampler: web.gpu.GPUSampler
    var irradianceSH: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** Pre-scaled SH coefficients for shader, 36 floats in stride-4 layout:
     *  [L00.rgb, 0, L1_1.rgb, 0, L10.rgb, 0, L11.rgb, 0, L2_2.rgb, 0,
     *   L2_1.rgb, 0, L20.rgb, 0, L21.rgb, 0, L22.rgb, 0] */

    var sphericalHarmonics: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** LOD generation scale for specular IBL sampling. Default 0.8 (matches BJS BaseTexture). */

    var lodGenerationScale: Double

    /** LOD generation offset for prefiltered cubemap sampling. Default 0. */

    var lodGenerationOffset: Double?
}
