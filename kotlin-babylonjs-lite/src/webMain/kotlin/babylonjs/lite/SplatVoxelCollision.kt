// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Validated voxel octree in the dataset's coordinate frame. Treat its arrays as read-only. */

external interface SplatVoxelCollision {
    val min: Point
    val max: Point
    val resolution: Double
    val depth: Double
    val nodes: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>
    val masks: js.typedarrays.Uint32Array<js.buffer.ArrayBuffer>
}
