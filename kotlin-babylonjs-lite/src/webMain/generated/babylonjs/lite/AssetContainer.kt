// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Result returned by loadGltf / loadBabylon.
 * Pass directly to addToScene() — it handles all fields automatically.
 *
 * - glTF: entities = [root TransformNode], animationGroups = loaded clips
 * - .babylon: entities = root SceneNodes (Mesh/TransformNode) + LightBase, clearColor from file
 */

@JsPlainObject
external interface AssetContainer {
    /** Scene entities. glTF: [root TransformNode]. .babylon: root nodes + lights. */

    var entities: js.array.ReadonlyArray<JsAny /* SceneNode | LightBase */>

    /** Animation groups from the file. addToScene() registers them with the scene-owned AnimationManager by default. */

    var animationGroups: (js.array.ReadonlyArray<AnimationGroup>)?

    /** Scene background color declared in the file. addToScene() applies it to scene.clearColor. */

    var clearColor: (web.gpu.GPUColorDict)?

    /** Camera parsed from the file. addToScene() sets it as scene.camera when present. */

    var camera: Camera?

    /** Cameras imported after `enableGltfCameras()` is called, in node-encounter order.
     *  Each is parented to its source node, so it inherits that node's animation and
     *  hierarchy live. Unlike `camera`, addToScene() never auto-activates one — pick one
     *  explicitly and assign it to `scene.camera`. */

    var cameras: (js.array.ReadonlyArray<Camera>)?

    /** KHR_materials_variants data. Use selectVariant() / getVariantNames() to interact. */

    var materialVariants: MaterialVariantData?

    /** KHR_xmp_json_ld metadata. `packets` are the JSON-LD packets declared at the
     *  document level; `assetPacket` is the packet referenced by `asset` (if any). */

    var xmpMetadata: AssetContainer_4?

    /** Bone-control handles, one per glTF skin. Present only when
     *  `enableBoneControl()` was called before loading; otherwise `undefined`.
     *  Drive bones via `getBoneByName()` + the `setBone*` functions. */

    var skeletons: (js.array.ReadonlyArray<Skeleton>)?

    /** Flow graphs parsed from the file (glTF KHR_interactivity). addToScene()
     *  binds and runs them via the scene's frame loop. */

    var flowGraphs: (js.array.ReadonlyArray<LoadedFlowGraph>)?

    /** Resolves after `addToScene()` has instantiated all loaded flow graphs. */

    var flowGraphRuntimes: (js.promise.Promise<js.array.ReadonlyArray<FgRuntime>>)?
}
