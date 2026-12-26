// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Current-frame material inputs for the opt-in Hi-Z reflection tracer. */

@JsPlainObject
external interface ScreenSpaceReflectionTaskConfig {
    var name: String?

    /** Linear HDR scene radiance BEFORE image processing; an HDR target alone does not guarantee linear PBR output.
     *  Reflections show whatever it holds. Transparent surfaces drawn into it write no depth, so they are reflected
     *  where the ray hits the surface behind them; render them after copying it to keep them out of reflections.
     *  When it has a mip chain (e.g. `createMipMappedRenderTarget`, refreshed by `createGenerateMipMapsTask` with
     *  `filter: tentMipmapFilter` after the radiance is drawn), rough reflections read their hit radiance from the mip
     *  matching the GGX cone; the LOD mapping assumes that filter (σ ≈ 0.62·2^lod pixels): box mips blur about 20% less
     *  and shimmer under camera motion. Without mips the receiver filter blurs them alone. */

    var sourceTexture: RenderTarget

    /** Hierarchical depth of the same frame: `createDepthPyramid` with `reduce: "nearestFarthest"`, built from the
     *  single-sample reverse-Z depth (cleared to zero) of the surfaces in the inputs, before SSR each frame (e.g.
     *  `createDepthPyramidTask`). Its source depth (read at full resolution) must match the other inputs' size. */

    var depthPyramid: DepthPyramid

    /** Signed view-space shading normal in RGB, geometry validity in A (geometry VIEW_NORMAL output). */

    var normalTexture: RenderTarget

    /** Linear F0 in RGB, perceptual smoothness in A (PBR geometry REFLECTIVITY output). */

    var reflectivityTexture: RenderTarget
    var camera: Camera
    var maxDistance: Double?
    var maxSteps: Double?

    /** Assumed thickness of visible surfaces: a ray passing behind one by at most this distance along the camera ray
     *  counts as a hit, in view-space units. Default 0.1. */

    var thickness: Double?

    /** Ray-origin offset along the shading normal, in view-space units. Default 0: the tracer never hits the receiver's own
     *  texel or its neighbours, and any offset moves the reflection of nearby objects by about that distance (a mirror
     *  raised by it). Raise it only where shading normals disagree with the depth buffer. */

    var bias: Double?

    /** Hit confidence fade near screen borders, in UV units. Zero disables it. Default 0.05. */

    var edgeFade: Double?

    /** Perceptual roughness above which surfaces are not traced (confidence 0). Default 0.6. */

    var maxRoughness: Double?

    /** Perceptual roughness where confidence starts fading to 0 at `maxRoughness`. Default `min(0.4, maxRoughness)`. */

    var roughnessFadeStart: Double?

    /** Specular reflectance (Schlick's Fresnel of the F0 at the pixel's view angle) below which pixels are not traced, like
     *  surfaces rougher than `maxRoughness`; confidence fades in up to twice it. A performance setting: dielectrics
     *  (F0 0.04) seen at moderate angles reflect too little to matter, and skipping them saves up to a third of the
     *  tracing in PBR scenes. Default 0: every reflective pixel is traced. */

    var minReflectance: Double?

    /** Scale of the GGX reflection cone that blurs rough reflections and selects the environment's LOD. 1 approximates
     *  the GGX lobe; 0 keeps mirror reflections at every roughness. Default 1. */

    var roughnessBlur: Double?

    /** Radiance reflected where confidence is missing: misses, rays leaving the screen, and reflective surfaces that
     *  are not traced (rougher than `maxRoughness`). Default none: those reflect nothing. */

    var environment: ScreenSpaceReflectionEnvironment?

    /** Multiplier of the environment radiance. Default 1. */

    var environmentIntensity: Double?

    /** Environment rotation around world Y in radians, like the scene's environment rotation. Default 0. */

    var environmentRotationY: Double?
}
