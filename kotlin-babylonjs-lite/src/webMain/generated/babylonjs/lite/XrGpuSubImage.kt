// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * A per-view sub-image of an XR layer: the WebGPU textures (and viewport) the app
 * renders one eye into for the current frame. Mirrors the draft `XRGPUSubImage`;
 * extends the shipped `XRSubImage` (which supplies `viewport`).
 */

external interface XrGpuSubImage {
    /** Color texture to render the view into. */

    val colorTexture: web.gpu.GPUTexture

    /** Depth/stencil texture, or `null` when the layer has no depth attachment. */

    val depthStencilTexture: (web.gpu.GPUTexture)?

    /** Motion-vector texture for space-warp reprojection, when supported. */

    val motionVectorTexture: (web.gpu.GPUTexture)?

    /** Descriptor (array layer / aspect) for the per-view {@link GPUTextureView}. */

    fun getViewDescriptor(): web.gpu.GPUTextureViewDescriptor
}
