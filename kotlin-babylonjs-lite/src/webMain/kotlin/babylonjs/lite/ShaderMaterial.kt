// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A custom WGSL material: compiled from user-supplied vertex/fragment sources
 *  with declared attributes, uniforms, samplers, external textures, and defines. Update its values
 *  via `setShaderUniform()` / `setShaderTexture()` and friends. */

@JsPlainObject
external interface ShaderMaterial : Material {
    val vertexSource: String
    val fragmentSource: String
    val attributes: js.array.ReadonlyArray<ShaderAttributeName>
    val uniformDecls: js.array.ReadonlyArray<ShaderUniformDecl>
    val samplerDecls: js.array.ReadonlyArray<ShaderSamplerDecl>
    val storageBufferDecls: js.array.ReadonlyArray<ShaderStorageBufferDecl>
    val defines: js.array.ReadonlyArray<ShaderDefine>
    val needAlphaBlending: Boolean
    val blendMode: String /* "alpha" | "additive" */

    /** Explicit blend-state override (see `ShaderMaterialOptions.blend`). */

    val blend: (web.gpu.GPUBlendState)?

    /** True for transmissive/refractive surfaces (see `ShaderMaterialOptions.transmissive`). */

    val transmissive: Boolean
    val needAlphaTesting: Boolean
    val backFaceCulling: Boolean
    val depthWrite: Boolean
    val depthCompare: web.gpu.GPUCompareFunction
    val depthOnlyFragment: Boolean
    val depthBias: Double
    val depthBiasSlopeScale: Double

    /** Optional stencil-test state baked into the main-pass pipeline (mask write / discard). Set after
     *  creation (`mat.stencil = { ... }`) and call `enableMaterialStencil()` before `registerScene`. Default
     *  none. See `StencilState`. */

    var stencil: StencilState?
}
