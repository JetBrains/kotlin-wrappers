// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * The draft WebGPU XR binding: creates compositor layers backed by WebGPU textures
 * and hands out per-view sub-images each frame. Babylon Lite uses only the
 * projection-layer subset (stereo rendering); other layer kinds (quad, cylinder,
 * equirect, cube) are out of scope for this pass.
 */

external interface XrGpuBinding {
    /** Native (1.0-scale) projection-layer resolution factor reported by the device. */

    val nativeProjectionScaleFactor: Double

    /** Create a stereo projection layer whose views are rendered with WebGPU. */

    fun createProjectionLayer(`init`: XrGpuProjectionLayerInit? = definedExternally): web.xr.XRProjectionLayer

    /** WebGPU sub-image (textures + viewport) for `view` of `layer` this frame. */

    fun getViewSubImage(layer: web.xr.XRProjectionLayer, view: web.xr.XRView): XrGpuSubImage

    /** Preferred swap-chain color format for this device/session. */

    fun getPreferredColorFormat(): web.gpu.GPUTextureFormat
}
