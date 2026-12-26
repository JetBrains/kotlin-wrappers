// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Eager render-target allocation and sampled attachment facades. */

@JsPlainObject
external interface RenderTargetTextureResult {
    val rt: RenderTarget

    /** Color attachment, or the depth attachment for a depth-only target. */

    val texture: Texture2D

    /** Sampled depth facade when explicitly requested with `withSampledDepthTexture`. */

    val depthTexture: Texture2D?
}
