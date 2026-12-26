// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Parse a Babylon NME graph (by snippet ID or inline JSON), emit WGSL, compile
 *  the GPU pipeline, and return a ready-to-render `NodeMaterial`.
 *  @param engine - Engine context.
 *  @param snippetId - Snippet server ID; ignored when `options.json` is supplied.
 *  @param options - Inline JSON, texture overrides, shadow generators, and graph flags.
 *  @returns A promise resolving to the compiled `NodeMaterial`. */

external fun parseNodeMaterialFromSnippet(
    engine: EngineContext,
    snippetId: String,
    options: ParseNodeMaterialOptions? = definedExternally,
): js.promise.Promise<NodeMaterial>
