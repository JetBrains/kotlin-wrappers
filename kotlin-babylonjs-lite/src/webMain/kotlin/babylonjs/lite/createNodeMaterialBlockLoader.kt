// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a graph-specific loader without retaining the general block registry.
 * Missing or duplicate block selections are errors; this loader never silently
 * falls back to the general registry. Select the full PBR block when the graph
 * uses advanced PBR inputs or specular anti-aliasing. */

external fun createNodeMaterialBlockLoader(blocks: js.array.ReadonlyArray<NodeMaterialBlock>): (className: String) -> js.promise.Promise<BlockEmitter>
