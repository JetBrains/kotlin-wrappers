// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Build state threaded through every emit call. */

@JsPlainObject
external interface NodeBuildState {
    val vertex: StageState
    val fragment: StageState
    val vertexAttributes: js.array.ReadonlyArray<VertexAttribute>
    val varyings: js.array.ReadonlyArray<Varying>
    val nodeUboFields: js.array.ReadonlyArray<UboField>
    val bindings: js.array.ReadonlyArray<BindingDecl>
    val textures: js.array.ReadonlyArray<NodeTextureBinding>

    /** PBRMetallicRoughnessBlock helper bodies are large, so the block records
     *  feature-specific helper requests here and node-material resolves them
     *  through dynamic imports after graph emission. */

    val pbrMrHelperRequests: js.array.ReadonlyArray<NodePbrMrHelperRequest>

    /** Active LoopBlock storage variables keyed by `${stage}|${blockId}` while
     *  the loop body is being emitted. StorageReadBlock/StorageWriteBlock use
     *  this to route their loopID object connection to the mutable WGSL var. */

    val loopVariables: js.collections.JsMap<JsString, NodeLoopVariable>

    /** Monotonic counter for SSA temp names, shared across stages. */

    var nextTemp: Double

    /** Set by any block that references the scene lights UBO (LightBlock,
     *  LightInformationBlock, …). The pipeline builder allocates a binding +
     *  struct decls + BGL entry when true. */

    var usesLightsUbo: Boolean

    /** Set by ScreenSizeBlock. The pipeline exposes the current canvas size via
     *  spare base scene-UBO scalars (no extra bindings / no per-graph UBO size change). */

    var usesScreenSize: Boolean

    /** Set by FragDepthBlock. The pipeline switches the fragment return type
     *  from a bare color to a `color+@builtin(frag_depth)` output struct. */

    var usesFragDepth: Boolean
    var usesClipPlanes: Boolean
    var usesMeshAttributeExists: Boolean

    /** Set by MorphTargetsBlock for geometry-pass rejection diagnostics. */

    var usesMorphTargets: Boolean

    /** Set by parseNodeMaterialFromSnippet when shadowGenerators are supplied.
     *  The pipeline allocates shadow bindings (texture + sampler + UBO) per
     *  shadow-casting light, emits light-space varyings in vs_main, and injects
     *  a `nme_computeShadowFactors` helper that LightBlock calls before the
     *  lighting loop. Zero entries = no bindings, no WGSL — invisible to scenes
     *  without shadows. */

    var shadowLights: js.array.ReadonlyArray<NodeBuildState_30>

    /** Set by ReflectionBlock or any block that needs scene env textures
     *  (specular cube + BRDF LUT + SH irradiance). The pipeline allocates
     *  4 group-1 bindings (env_iblTexture/sampler + env_brdfLUT/sampler) and
     *  reads SH coefficients + envRotationY + lodGenerationScale from the
     *  canonical frame-graph scene UBO. Materials without env
     *  pay zero — empty default. */

    var usesEnv: Boolean

    /** Set by ClearCoatBlock; tells PBRMetallicRoughnessBlock to walk into
     *  the connected ClearCoatBlock and emit the clear-coat layer code path
     *  (extra GGX layer + Fresnel modulation of the base specular). */

    var usesClearcoat: Boolean

    /** Set by SheenBlock; tells PBRMetallicRoughnessBlock to add the Charlie
     *  NDF + Ashikhmin visibility sheen layer (cloth/velvet look). */

    var usesSheen: Boolean

    /** Set by AnisotropyBlock; reserved for future anisotropic GGX path.
     *  Currently used only to validate marker plumbing in scene 70 — at
     *  intensity=0 the BJS anisotropic path reduces to standard GGX. */

    var usesAnisotropy: Boolean

    /** Set by IridescenceBlock; tells PBRMetallicRoughnessBlock to replace the
     *  base-layer F0 by the thin-film interference Fresnel color before direct
     *  and IBL specular evaluation. */

    var usesIridescence: Boolean

    /** Set by SubSurfaceBlock; reserved for future SS path. Marker only. */

    var usesSubsurface: Boolean

    /** When false (default), BonesBlock emits a pass-through of its `world`
     *  input — no skeleton binding is required. Set to true only when every
     *  mesh using this material has a skeleton. */

    var hasSkeleton: Boolean

    /** When false (default), InstancesBlock passes through the uniform world
     *  matrix. Set to true when thin-instance attributes are bound. */

    var hasInstances: Boolean

    /** Set by InstancesBlock.instanceID. Adds the WGSL vertex instance builtin only for graphs that read it. */

    var usesInstanceIndex: Boolean
}
