// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createUniformEffectRenderTask`: the uniform effect to draw, its render target, and optional clear state. */

@JsPlainObject
external interface UniformEffectRenderTaskConfig {
    var name: String
    var effect: UniformEffectWrapper
    var target: RenderTarget
    var clear: Boolean?
    var clearColor: (web.gpu.GPUColorDict)?
}
