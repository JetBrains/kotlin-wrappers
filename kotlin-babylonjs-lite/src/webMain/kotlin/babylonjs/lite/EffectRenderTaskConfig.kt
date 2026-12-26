// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration for `createEffectRenderTask`: the effect to draw, its render target, and optional clear state. */

@JsPlainObject
external interface EffectRenderTaskConfig {
    var name: String
    var effect: EffectWrapper
    var target: RenderTarget
    var clear: Boolean?
    var clearColor: (web.gpu.GPUColorDict)?
}
