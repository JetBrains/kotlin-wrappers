// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface PbrMaterialPropsPartial_54 {
    /** Optional opt-in material plugins (custom WGSL + uniforms + samplers layered
     *  on top of the built-in PBR pipeline). Attach via `material.plugins = [plugin]`,
     *  then call `enableMaterialPlugins(scene)` before `registerScene`. */

    val plugins: (js.array.ReadonlyArray<MaterialPlugin>)?
    val baseColorTexture: Texture2D?

    /** Linear RGB/A factor multiplied with the base-color texture (glTF baseColorFactor). Default [1,1,1,1]. */

    val baseColorFactor: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?
    val normalTexture: Texture2D?

    /** Normal map scale (glTF normalTexture.scale). Default 1.0. */

    val normalTextureScale: Double?

    /** Occlusion-Roughness-Metallic packed: R=occ, G=rough, B=metal. */

    val ormTexture: Texture2D?
    val emissiveTexture: Texture2D?

    /** KHR_materials_pbrSpecularGlossiness: RGB=specular, A=glossiness. */

    val specGlossTexture: Texture2D?

    /** Whether material is double-sided (disables back-face culling). */

    val doubleSided: Boolean?

    /** Overall material alpha (0=fully transparent, 1=opaque). Default 1.0. */

    val alpha: Double?

    /** Enable alpha blending (glTF alphaMode "BLEND"). Enables radianceOverAlpha + specularOverAlpha. */

    val alphaBlend: Boolean?

    /** Scale factor for environment/IBL contribution. Default 1.0. */

    val environmentIntensity: Double?

    /** Scale factor for direct light contribution. Default 1.0. */

    val directIntensity: Double?

    /** Whether direct point/spot lights use physical inverse-square falloff.
     *  Default true, matching Babylon.js PBRMaterial. Set false for Standard-style
     *  linear range + spot exponent falloff (`usePhysicalLightFalloff = false`). */

    val usePhysicalLightFalloff: Boolean?

    /** Dielectric F0 reflectance (default 0.04, glass ≈ 0.2). */

    val reflectance: Double?

    /** glTF metallicFactor multiplier applied over ORM.b metallic channel. Default 1.0. */

    val metallicFactor: Double?

    /** glTF roughnessFactor multiplier applied over ORM.g roughness channel. Default 1.0. */

    val roughnessFactor: Double?

    /** Strength of ambient occlusion from ORM R channel. Default 1.0; 0.0 ignores R channel. */

    val occlusionStrength: Double?

    /** glTF-derived UV set index for the occlusion texture: 0 = first UV set (TEXCOORD_0),
     *  1 = second UV set (TEXCOORD_1). Default 0. Populated only by the glTF loader paths
     *  (gltf-pbr-builder-ext and KHR_texture_basisu). It selects WHICH UV set occlusion samples;
     *  whether UV2 gets plumbed at all is gated by `_uv2Mask` (occlusion contributes bit 32),
     *  which the slow path computes from this same value — so every occlusion-on-UV1 glTF
     *  material also carries `_uv2Mask`. Setting this alone (without `_uv2Mask`) does not force
     *  UV2 plumbing. */

    val occlusionTexCoord: Double?

    /** Separate occlusion texture sampled with UV2 when occlusionTexCoord=1.
     *  R channel is occlusion. When set, ORM.r is NOT used for occlusion. */

    val occlusionTexture: Texture2D?

    /** Tangent-space bent normal map (linear RGB, same encoding as a normal map) sampled with UV1.
     *  Replaces the analytic specular occlusion of the environment reflection with a
     *  spherical-Gaussian visibility-cone estimate driven by the bent normal and ambient occlusion.
     *  Only active on lit materials with an environment (IBL) and an occlusion texture
     *  (`ormTexture` or `occlusionTexture`, with `occlusionStrength > 0`).
     *  Maps to BJS PBRMaterial.bentNormalTexture. Explicit opt-in: call `enableBentNormals()`
     *  before `registerScene` (otherwise ignored; keeps other bundles free of bent-normal code). */

    val bentNormalTexture: Texture2D?

    /** Blend factor of the bent normal occlusion (clamped to [0,1]). Default 1.0.
     *  Maps to BJS `bentNormalTexture.level`. */

    val bentNormalStrength: Double?

    /** Baked lightmap texture. Added to the shaded color by default, or multiplied
     *  when `useLightmapAsShadowmap` is true. Set via {@link setPbrLightmap}. */

    val lightmapTexture: Texture2D?

    /** Lightmap intensity multiplier (Babylon.js `lightmapTexture.level`). Default 1.0. */

    val lightmapLevel: Double?

    /** UV set sampled by the lightmap: 0 = TEXCOORD_0, 1 = TEXCOORD_1. Default 1. */

    val lightmapCoordIndex: (Double /* 0 | 1 */)?

    /** Multiply the shaded color by the lightmap instead of adding it. Default false. */

    val useLightmapAsShadowmap: Boolean?

    /** Decode the sampled lightmap from sRGB to linear before composition. Default false. */

    val gammaLightmap: Boolean?

    /** Enable specular anti-aliasing on IBL alphaG (matches BJS SPECULARAA). Default false.
     *  Set automatically by the glTF loader for materials loaded from glTF files. */

    val enableSpecularAA: Boolean?

    /** Optional stencil-test state baked into the main-pass pipeline. Lets this material write the stencil buffer
     *  where it draws (mask) or discard where another material wrote it. Default none. See `StencilState`. */

    val stencil: StencilState?
}
