// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Depth state of a {@link RenderShader}. The depth format comes from the render target at draw time. */

@JsPlainObject
external interface RenderShaderDepthOptions {
    val depthWriteEnabled: Boolean?

    /** Defaults to Lite's reverse-Z `"greater-equal"`. */

    val depthCompare: (web.gpu.GPUCompareFunction)?
}
