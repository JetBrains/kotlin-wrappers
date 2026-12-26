// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options describing a ShaderMaterial: WGSL sources, attributes, uniforms,
 *  samplers, external textures, defines, and blend/depth state. Passed to `createShaderMaterial()`. */

@JsPlainObject
external interface ShaderMaterialOptions {
    val name: String?
    val vertexSource: String
    val fragmentSource: String
    val attributes: js.array.ReadonlyArray<ShaderAttributeName>
    val uniforms: (js.array.ReadonlyArray<ShaderUniformOption>)?
    val samplers: (js.array.ReadonlyArray<JsAny /* string | ShaderSamplerDecl */>)?
    val externalTextures: (js.array.ReadonlyArray<JsString>)?
    val storageBuffers: (js.array.ReadonlyArray<ShaderStorageBufferOption>)?
    val defines: ShaderDefineMap?

    /** Bind and inject the mesh's optional thin-instance RGBA stream for this material. Disable on
     *  color-independent overrides (for example a depth caster) that need only the instance matrices. */

    val useThinInstanceColors: Boolean?
    val needAlphaBlending: Boolean?

    /** Blend equation used when `needAlphaBlending` is set. "alpha" (default) is
     *  standard src-over; "additive" adds the fragment's premultiplied-by-alpha
     *  color to the framebuffer, which is the right choice for glows/light FX. */

    val blendMode: (String /* "alpha" | "additive" */)?

    /** Explicit color-target blend state. When provided it REPLACES the blend `needAlphaBlending`/
     *  `blendMode` would have chosen entirely — e.g. a material compositing color as ordinary
     *  src-over while stamping the target's ALPHA channel to a fixed value (alpha zero/zero). */

    val blend: (web.gpu.GPUBlendState)?

    /** Mark this surface as transmissive/refractive: the renderer grabs the opaque scene color
     *  behind it just before it draws, so the fragment can sample what is *through* it (water,
     *  glass). Requires `needAlphaBlending` (the surface composites over the grabbed scene
     *  color). Enable the scene-color grab on the surface's render task with
     *  `enableRenderTaskTransmission`, then bind the resulting texture via `setShaderTexture`.
     *  Default false. */

    val transmissive: Boolean?
    val needAlphaTesting: Boolean?
    val backFaceCulling: Boolean?

    /** Depth-buffer writes for this material's draws. Defaults to `true` for opaque materials and
     *  `false` for alpha-blended ones (`needAlphaBlending`). An EXPLICIT value always wins: a blended
     *  volume/veil may set `depthWrite: true` to publish its fragment depth so later draws depth-test
     *  against it instead of compositing over it. */

    val depthWrite: Boolean?
    val depthCompare: (web.gpu.GPUCompareFunction)?

    /** Compile/run the fragment stage even for depth-only render targets (no colour attachments).
     *  Use for depth-only casters that need `discard` (alpha/clip masks). The fragment shader must not
     *  declare colour outputs when drawn into a depth-only target. Default false. */

    val depthOnlyFragment: Boolean?

    /** Constant depth-bias added in the pipeline's depth-stencil state (units of the depth format's minimum
     *  representable value). Lets a surface that hugs another (e.g. tiles overlapping a cone, decals) win the
     *  depth test consistently and avoid z-fighting. Default 0 (no bias). */

    val depthBias: Double?

    /** Slope-scaled depth bias — extra bias proportional to the depth gradient, so steeply-angled (grazing)
     *  surfaces get more bias. Pairs with `depthBias` to kill z-fighting at oblique angles. Default 0. */

    val depthBiasSlopeScale: Double?

    /** Primitive topology for this material. Defaults to `triangle-list`.
     *  Strip topologies are not supported because their required index format is mesh-specific. */

    val topology: (String /* "point-list" | "line-list" | "triangle-list" */)?
}
