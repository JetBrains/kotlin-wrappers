// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Common base for all scene entities: TRS transform, parent/children hierarchy, and a cached world matrix. */

external interface SceneNode {
    var name: String
    var children: js.array.ReadonlyArray<SceneNode>
    val position: ObservableVec3

    /** Quaternion rotation — source of truth for the local matrix. */

    val rotationQuaternion: ObservableQuat

    /** Euler XYZ bidirectional proxy — reads decompose current quat; writes update quat atomically. */

    val rotation: EulerProxy
    val scaling: ObservableVec3
    var parent: IWorldMatrixProvider?
    val worldMatrix: Mat4
    val worldMatrixVersion: Double

    /** Self-visibility. Undefined/true = visible; `false` skips render + camera AABB.
     *
     *  Read-only: change it with `setMeshVisible(node, visible)`, which cascades the value to
     *  descendants and invalidates cached opaque render bundles. A plain field write would do
     *  neither, leaving a hidden mesh drawing or a revealed mesh missing. */

    val visible: Boolean?

    /** User metadata. glTF loads populate `metadata.gltf.extras` when source extras exist. */

    var metadata: LiteMetadata?
}
