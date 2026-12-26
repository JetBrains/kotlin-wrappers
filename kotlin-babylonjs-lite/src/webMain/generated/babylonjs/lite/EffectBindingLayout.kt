// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Describes a single bind-group entry (binding slot, kind, and type details) for an effect wrapper. */

@JsPlainObject
external interface EffectBindingLayout {
    var name: String?
    var binding: Double
    var kind: EffectBindingKind
    var visibility: (web.gpu.GPUShaderStage)?
    var uniformByteLength: Double?
    var textureSampleType: (web.gpu.GPUTextureSampleType)?

    /** Texture view dimension for a `texture` binding (default `"2d"`). Set `"2d-array"`/`"cube"`/… so a
     *  fullscreen effect can sample an array/cube texture (e.g. the CSM cascade depth array). */

    var viewDimension: (web.gpu.GPUTextureViewDimension)?
    var samplerType: (web.gpu.GPUSamplerBindingType)?
    var textureBinding: (JsAny /* string | number */)?
}
