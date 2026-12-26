// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sampler / format overrides for `createRenderTexture2D()`. */

@JsPlainObject
external interface RenderTexture2DOptions {
    /** Address mode U. Default 'clamp-to-edge'. */

    var addressModeU: (web.gpu.GPUAddressMode)?

    /** Address mode V. Default 'clamp-to-edge'. */

    var addressModeV: (web.gpu.GPUAddressMode)?

    /** Min filter. Default 'linear'. */

    var minFilter: (web.gpu.GPUFilterMode)?

    /** Mag filter. Default 'linear'. */

    var magFilter: (web.gpu.GPUFilterMode)?

    /**
     * Color format. Default `engine.format` so it can be sampled and presented.
     *
     * ⚠️ Only the default `engine.format` is compatible with a `SpriteRenderer`
     * target (`setSpriteRendererTarget`): sprite pipelines are created with
     * `engine.format`, and a render pass whose color attachment format differs from
     * the bound pipeline fails WebGPU validation at pass begin. Override this **only**
     * for offscreen targets you render into by some OTHER means (a custom pass /
     * `EffectRenderer`), never as a sprite-render target.
     */

    var format: (web.gpu.GPUTextureFormat)?
}
