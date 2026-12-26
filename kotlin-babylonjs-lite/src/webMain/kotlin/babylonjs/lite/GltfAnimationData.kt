// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Everything the animation system needs, parsed from a glTF file. */

@JsPlainObject
external interface GltfAnimationData {
    val clips: js.array.ReadonlyArray<AnimationClip>
    val nodes: js.array.ReadonlyArray<NodeRest>
    val skeletons: js.array.ReadonlyArray<SkeletonBinding>
    val morphBindings: js.array.ReadonlyArray<MorphBinding>

    /** Scene-node targets indexed by glTF node index. Used to write plain node-TRS
     *  channels (non-skeletal node animation) back onto the live scene graph so the
     *  affected meshes — and their descendants — actually move. */

    val nodeTargets: js.array.ReadonlyArray<AnimatedNodeTarget>

    /** Node indices excluded from node-TRS writeback: skin joints (driven by the
     *  skeleton path) plus skinned-mesh nodes and all their ancestors (their bone
     *  matrices bake an `invMeshWorld` captured at load, so moving them at runtime
     *  would double-transform the skinned vertices). */

    val excludedNodeIndices: js.collections.ReadonlySet<JsNumber>

    /** glTF node names indexed by node index (undefined for unnamed nodes). Used by
     *  {@link AnimationGroupMask} to resolve include/exclude target names to the node
     *  indices its channels animate. */

    val nodeNames: js.array.ReadonlyArray<JsString>

    /** Shared node-index → bone override map, present only when `enableBoneControl()`
     *  installed bone control. Handed to every AnimationController so a playing clip
     *  honours user bone overrides (animation wins per-component). `undefined` on the
     *  default path. Typed as `unknown` value to keep the internal `BoneOverride`
     *  shape out of the public API surface. */

    val boneOverrides: (js.collections.ReadonlyMap<JsNumber, JsAny?>)?
}
