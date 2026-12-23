// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Build + attach a runtime for every flow graph loaded onto a container. Binds
 *  the graph's pre-resolved accessors, the container's animation groups (indexed
 *  by glTF order), and scene-owned animation capabilities, then drives each
 *  runtime through the scene's frame loop. Returns the attached runtimes. */

external fun runFlowGraphs(
    scene: SceneContext,
    loaded: js.array.ReadonlyArray<LoadedFlowGraph>,
    animations: (js.array.ReadonlyArray<AnimationGroup>)? = definedExternally,
): js.promise.Promise<js.array.ReadonlyArray<FgRuntime>>
