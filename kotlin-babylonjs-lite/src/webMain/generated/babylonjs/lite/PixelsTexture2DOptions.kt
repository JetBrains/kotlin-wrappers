// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sampler and format overrides for `createTexture2DFromPixels()`. */

@JsPlainObject
external interface PixelsTexture2DOptions {
    /** Address mode U. Default 'clamp-to-edge'. */

    var addressModeU: (web.gpu.GPUAddressMode)?

    /** Address mode V. Default 'clamp-to-edge'. */

    var addressModeV: (web.gpu.GPUAddressMode)?

    /** Min filter. Default 'nearest'. */

    var minFilter: (web.gpu.GPUFilterMode)?

    /** Mag filter. Default 'nearest'. */

    var magFilter: (web.gpu.GPUFilterMode)?

    /** Use sRGB format (rgba8unorm-srgb) so the hardware converts to linear on
     *  sample. Use for color data; leave false for lookup tables. Default false. */

    var srgb: Boolean?
}
