// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sampler and format options for `createTexture2DArray()`. */

@JsPlainObject
external interface TextureArrayOptions {
    /** Generate a full mip chain for each layer on upload. Default true. */

    var mipMaps: Boolean?

    /** Use sRGB format (rgba8unorm-srgb) so the hardware converts to linear on
     *  sample. Use for color/albedo layers in PBR workflows. Default false. */

    var srgb: Boolean?

    /** Texel format, for data arrays such as `rgba16float` tile pages. Overrides `srgb`. Default
     *  `rgba8unorm`. Image uploads need a format `copyExternalImageToTexture` accepts; fill other
     *  formats with `updateTextureRegion` or render into a layer through `createTextureRenderTarget`. */

    var format: (web.gpu.GPUTextureFormat)?

    /** Address mode U. Default 'repeat'. */

    var addressModeU: (web.gpu.GPUAddressMode)?

    /** Address mode V. Default 'repeat'. */

    var addressModeV: (web.gpu.GPUAddressMode)?

    /** Min filter. Default 'linear'. */

    var minFilter: (web.gpu.GPUFilterMode)?

    /** Mag filter. Default 'linear'. */

    var magFilter: (web.gpu.GPUFilterMode)?
}
