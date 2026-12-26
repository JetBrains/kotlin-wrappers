// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Handle to an active WebGPU XR session. Pure state; drive lifecycle with {@link exitXr}. */

@JsPlainObject
external interface XrSessionContext {
    val mode: XrSessionMode
    val session: web.xr.XRSession
    val binding: XrGpuBinding
    val layer: web.xr.XRProjectionLayer

    /** Active reference space the session renders + tracks input against. Teleportation
     *  swaps this for an offset space to move the viewer. */

    val referenceSpace: web.xr.XRReferenceSpace
    val scene: SceneContext
    val engine: EngineContext
    val colorFormat: web.gpu.GPUTextureFormat
    val depthFormat: (web.gpu.GPUTextureFormat)?

    /** Per-eye cameras, in `XRViewerPose.views` order. Populated on the first frame. */

    val cameras: js.array.ReadonlyArray<XrCamera>

    /** Input manager, or `null` when input tracking is disabled. */

    val input: XrInputManager?
}
