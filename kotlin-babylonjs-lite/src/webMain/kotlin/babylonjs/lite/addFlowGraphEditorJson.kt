// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Parse and attach editor JSON to a scene, sharing the scene event bus across
 * every graph/context just like a Babylon.js FlowGraphCoordinator. */

external fun addFlowGraphEditorJson(
    scene: SceneContext,
    serialized: JsAny?,
    wiring: FgWiring? = definedExternally,
    options: EditorValueParseOptions? = definedExternally,
): js.promise.Promise<js.array.ReadonlyArray<FgRuntime>>
