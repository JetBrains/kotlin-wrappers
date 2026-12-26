// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A flow graph loaded from a file (e.g. glTF KHR_interactivity), carried on the
 *  `AssetContainer` until `addToScene` wires it to the scene. Spec-agnostic: the
 *  graph + its JSON-pointer accessors are fully resolved at load time; animations
 *  and capabilities are bound at attach time from the scene/container. */

@JsPlainObject
external interface LoadedFlowGraph {
    val graph: FgGraph

    /** glTF KHR graphs are right-handed; editor graphs preserve their serialized setting. */

    val rightHanded: Boolean?

    /** JSON-pointer-string → resolved scene-object accessor. */

    val accessors: js.objects.Record<JsString, FgAccessor>
    val resolveAccessor: ((pointer: String, scene: SceneContext, animations: js.array.ReadonlyArray<AnimationGroup>) -> FgAccessor)?
}
