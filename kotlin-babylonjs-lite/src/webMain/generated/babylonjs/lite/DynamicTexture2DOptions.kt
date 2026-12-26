// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sampler, format, and mipmap overrides for {@link createDynamicTexture}. */

@JsPlainObject
external interface DynamicTexture2DOptions {
    /** Address mode U. Default 'clamp-to-edge'. */

    var addressModeU: (web.gpu.GPUAddressMode)?

    /** Address mode V. Default 'clamp-to-edge'. */

    var addressModeV: (web.gpu.GPUAddressMode)?

    /** Min filter. Default 'linear'. */

    var minFilter: (web.gpu.GPUFilterMode)?

    /** Mag filter. Default 'linear'. */

    var magFilter: (web.gpu.GPUFilterMode)?

    /** Generate a mip chain (rebuilt after each {@link updateDynamicTexture}).
     *  Default false. */

    var mipMaps: Boolean?

    /** Use sRGB format (rgba8unorm-srgb) so the hardware converts to linear on
     *  sample. Use for colour content (text labels, procedural patterns) fed to a
     *  PBR/standard material; leave false for data. Default false. */

    var srgb: Boolean?
}
