// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createComputeShader}. The source contains complete WGSL declarations. */

@JsPlainObject
external interface ComputeShaderOptions {
    val name: String?
    val computeSource: String
    val entryPoint: String?
    val bindings: (js.array.ReadonlyArray<ComputeBindingDecl>)?

    /** Use WebGPU's shader-derived bind-group layouts instead of explicit declarations. */

    val automaticLayout: Boolean?
}
