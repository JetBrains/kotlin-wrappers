// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Application-defined fullscreen color pass, using the built-in post-process binding convention. */

@JsPlainObject
external interface CustomPostProcessTaskConfig : PostProcessTaskSettings {
    /** WGSL defining `fn applyPostProcess(color: vec4f, uv: vec2f) -> vec4f`. */

    var fragmentWGSL: String

    /** Uniform declarations at group 0 / binding `2 + extraTextures.length` (2 without extras). */

    var uniformWGSL: String?

    /** Uniform payload size in bytes; allocation is rounded up to 16 bytes. */

    var uniformByteLength: Double?

    /** Fill reusable, zeroed float storage on record and `task.updateUniforms()`. */

    var writeUniforms: ((`data`: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>) -> Unit)?

    /** Declare additional `texture_2d<f32>` inputs at group 0 / bindings `2 + i`. */

    var extraTextureWGSL: String?

    /** Borrowed, filterable single-sample color targets, in binding order. */

    var extraTextures: (js.array.ReadonlyArray<RenderTarget>)?
}
