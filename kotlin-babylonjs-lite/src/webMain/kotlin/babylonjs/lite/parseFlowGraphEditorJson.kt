// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Parse coordinator JSON or legacy single-graph JSON saved by Babylon.js's
 * Flow Graph Editor. Each serialized execution context becomes an independent
 * Lite graph instance so context-local values remain isolated. */

external fun parseFlowGraphEditorJson(
    serialized: JsAny?,
    options: EditorValueParseOptions? = definedExternally,
): js.promise.Promise<ParsedEditorFlowGraphs>
