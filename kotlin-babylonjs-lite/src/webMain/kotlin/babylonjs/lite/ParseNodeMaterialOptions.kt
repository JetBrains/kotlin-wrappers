// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `parseNodeMaterialFromSnippet()`. */

@JsPlainObject
external interface ParseNodeMaterialOptions {
    val snippetServer: String?

    /** Pre-resolved JSON (object or string). When provided, bypasses the network. */

    val json: (JsAny /* string | object */)?

    /** Texture overrides keyed by TextureBlock / ImageSourceBlock name. */

    val textures: (js.objects.Record<JsString, Texture2D>)?

    /** Shadow generators to integrate into the material. Each contributes
     *  one shadow-light slot whose lightIndex is the position of its light in
     *  `scene.lights` at the time of rendering. Materials built without this
     *  option have zero shadow bindings / zero shadow WGSL. */

    val shadowGenerators: (js.array.ReadonlyArray<ShadowGenerator>)?

    /** For each entry in shadowGenerators, the index of the owning light in
     *  scene.lights. When omitted, defaults to [0, 1, …] (first N lights). */

    val shadowLightIndices: (js.array.ReadonlyArray<JsNumber>)?

    /** When true, BonesBlock produces a skinned world matrix (requires all
     *  meshes using this material to have a skeleton). Default false. */

    val hasSkeleton: Boolean?

    /** When true, InstancesBlock wires per-instance attributes. Default false. */

    val hasInstances: Boolean?

    /** Optional graph-specific block loader. Avoids the full default registry when callers know the exact block set.
     *  Custom emitters may preserve the established flag-only contracts by setting `state.usesMorphTargets` or
     *  `state.usesLightsUbo`; the async parser loads the corresponding feature when no private seam was installed. */

    val blockLoader: ((className: String) -> js.promise.Promise<BlockEmitter>)?
}
