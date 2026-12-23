// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Connects a skeleton to its GPU bone texture for per-frame updates. */

external interface SkeletonBinding {
    val jointNodes: js.array.ReadonlyArray<JsNumber>
    val inverseBindMatrices: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val invMeshWorld: Mat4
    val boneTexture: web.gpu.GPUTexture
    val boneCount: Double
    val boneMatrices: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val runtimeSkeleton: SkeletonData?
}
