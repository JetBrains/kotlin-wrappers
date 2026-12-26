// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Inputs matching Babylon.js FrameGraphClearTextureTask, using concrete render targets. */

@JsPlainObject
external interface ClearTextureTaskConfig {
    var name: String?
    var targetTexture: (JsAny /* RenderTarget | RenderTarget[] */)?
    var depthTexture: RenderTarget?
    var color: (web.gpu.GPUColorDict)?
    var clearColor: Boolean?
    var convertColorToLinearSpace: Boolean?
    var clearDepth: Boolean?
    var clearStencil: Boolean?
    var stencilValue: Double?
}
