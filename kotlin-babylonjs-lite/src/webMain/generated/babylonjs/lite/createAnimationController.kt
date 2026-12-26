// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

external fun createAnimationController(
    clip: AnimationClip,
    nodes: js.array.ReadonlyArray<NodeRest>,
    skeletons: js.array.ReadonlyArray<SkeletonBinding>,
    morphBindings: js.array.ReadonlyArray<MorphBinding>,
    nodeTargets: (js.array.ReadonlyArray<AnimatedNodeTarget>)?,
    excludedNodeIndices: (js.collections.ReadonlySet<JsNumber>)?,
    boneOverrides: (js.collections.ReadonlyMap<JsNumber, JsAny?>)?,
    nodeNames: (js.array.ReadonlyArray<JsString>)? = definedExternally,
): AnimationController
