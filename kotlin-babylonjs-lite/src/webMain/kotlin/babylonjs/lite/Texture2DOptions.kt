// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sampler, format, and decode options for `loadTexture2D()`. */

@JsPlainObject
external interface Texture2DOptions {
    /** Generate mipmaps. Default true. */

    var mipMaps: Boolean?

    /** Address mode U. Default 'repeat'. */

    var addressModeU: (web.gpu.GPUAddressMode)?

    /** Address mode V. Default 'repeat'. */

    var addressModeV: (web.gpu.GPUAddressMode)?

    /** Min filter. Default 'linear'. */

    var minFilter: (web.gpu.GPUFilterMode)?

    /** Mag filter. Default 'linear'. */

    var magFilter: (web.gpu.GPUFilterMode)?

    /** Flip Y axis during upload. Default true (matches Babylon.js convention). */

    var invertY: Boolean?

    /** Use sRGB format (rgba8unorm-srgb). Enables hardware sRGB→linear on sample.
     *  Use for color/albedo textures in PBR workflows. Default false. */

    var srgb: Boolean?

    /** Premultiply alpha at decode time. Default false (straight RGBA, matches PNG-on-disk).
     *  Set true for sprite atlases that will be rendered with a premultiplied blend pipeline
     *  (`srcFactor: ONE`); doing so produces mathematically correct soft edges and stacked
     *  translucency. */

    var premultiplyAlpha: Boolean?
}
