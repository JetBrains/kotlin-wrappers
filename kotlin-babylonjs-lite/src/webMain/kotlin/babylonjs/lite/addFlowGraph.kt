// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Imperatively build, attach, and drive a flow graph on a scene WITHOUT a glTF
 *  asset (BJS `FlowGraphCoordinator.addFlowGraph` + run). Defaults to the
 *  scene-owned animation caps and the shared scene bus (so it can exchange custom
 *  events with other graphs); both are overridable via `wiring`. The runtime
 *  starts on the next frame and auto-disposes on scene dispose. */

external fun addFlowGraph(
    scene: SceneContext,
    graph: FgGraph,
    wiring: FgWiring? = definedExternally,
    opts: AddFlowGraph? = definedExternally,
): js.promise.Promise<FgRuntime>
