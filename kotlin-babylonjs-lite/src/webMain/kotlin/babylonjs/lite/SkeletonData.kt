// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Skeleton GPU data — bone texture + vertex buffers for skinning.
 *  Created by createSkeleton() in skeleton/create-skeleton.ts.
 *  Attached to mesh.skeleton. */

@JsPlainObject
external interface SkeletonData {
    val boneTexture: web.gpu.GPUTexture
    val boneCount: Double
    val jointsBuffer: web.gpu.GPUBuffer
    val weightsBuffer: web.gpu.GPUBuffer
    val joints: JsAny /* Uint16Array | Uint8Array */
    val weights: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>
    val boneMatrices: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** Extra joints/weights for 8-bone skinning (JOINTS_1/WEIGHTS_1). */

    val joints1Buffer: (web.gpu.GPUBuffer)?
    val weights1Buffer: (web.gpu.GPUBuffer)?
    val joints1: (JsAny /* Uint16Array | Uint8Array */)?
    val weights1: (js.typedarrays.Float32Array<js.buffer.ArrayBuffer>)?
}
