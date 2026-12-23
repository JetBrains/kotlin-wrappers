// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Clear selected color, depth, and stencil aspects in place. Input targets are borrowed. */

external interface ClearTextureTask : Task {
    var targetTexture: (JsAny /* RenderTarget | RenderTarget[] */)?
    var depthTexture: RenderTarget?
    var color: web.gpu.GPUColorDict
    var clearColor: Boolean
    var convertColorToLinearSpace: Boolean
    var clearDepth: Boolean
    var clearStencil: Boolean
    var stencilValue: Double

    /** First color target, or undefined for a depth-only clear. */

    val outputTexture: RenderTarget?
    val outputDepthTexture: RenderTarget?
}
