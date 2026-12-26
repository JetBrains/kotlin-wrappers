// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Shared base for all light types.
 *  Provides pipeline integration callbacks so render pipelines are light-agnostic. */

external interface LightBase : SceneNode {
    val lightType: String

    /** Mesh IDs excluded from this light. If set, these meshes are NOT lit by this light. */

    var excludedMeshIds: (js.collections.ReadonlySet<JsString>)?

    /** If non-empty, ONLY these mesh IDs are lit by this light. Takes priority over excludedMeshIds. */

    var includedOnlyMeshIds: (js.collections.ReadonlySet<JsString>)?

    /** Meshes excluded from this light by object identity. Applied before the ID sets. */

    var excludedMeshes: (js.collections.ReadonlySet<Mesh>)?

    /** If non-empty, ONLY these meshes are lit by this light, minus any in {@link excludedMeshes}.
     *  Applied before the ID sets. */

    var includedOnlyMeshes: (js.collections.ReadonlySet<Mesh>)?

    /** Shadow generator attached to this light. Set this to make the light cast shadows. */

    var shadowGenerator: ShadowGenerator?
}
