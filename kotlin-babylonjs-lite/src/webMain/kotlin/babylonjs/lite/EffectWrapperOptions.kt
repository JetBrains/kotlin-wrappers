// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Configuration for `createEffectWrapper`: the fullscreen fragment shader plus optional vertex shader, bindings, and blend state. */

external interface EffectWrapperOptions {
    var name: String?
    var fragmentWGSL: String
    var vertexWGSL: String?
    var bindings: (js.array.ReadonlyArray<EffectBindingLayout>)?
    var blend: (web.gpu.GPUBlendState)?
}
