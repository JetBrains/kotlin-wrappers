// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Resolve a node-block emitter, including the geometry-renderer terminal
 * (`GeometryTextureOutputBlock`). Pass as `blockLoader` to
 * `parseNodeMaterialFromSnippet` for node-material geometry-renderer scenes so
 * ordinary node scenes don't bundle the geometry block.
 */

external fun loadNodeBlockEmitterWithGeometry(className: String): js.promise.Promise<BlockEmitter>
