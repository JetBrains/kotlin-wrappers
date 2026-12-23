// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a geometry-renderer task. All GPU resources are allocated lazily
 *  during the first `record()` call (when the frame graph is built). */

external fun createGeometryRendererTask(
    config: GeometryRendererTaskConfig,
    engine: EngineContext,
    scene: SceneContext,
): GeometryRendererTask
