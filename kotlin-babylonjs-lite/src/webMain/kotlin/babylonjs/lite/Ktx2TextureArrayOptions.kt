// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createTexture2DArrayFromKtx2}. */

@JsPlainObject
external interface Ktx2TextureArrayOptions {
    /** Generate a full mip chain for each layer on upload. Default true. */

    var generateMipMaps: Boolean?

    /** Use sRGB sampling (rgba8unorm-srgb) for color/albedo layers. Default false. */

    var srgb: Boolean?

    /** Mark the unflipped upload for V inversion at sampling time. Default false. */

    var invertY: Boolean?

    /** Minification filter. Default linear. */

    var minFilter: (web.gpu.GPUFilterMode)?

    /** Magnification filter. Default linear. */

    var magFilter: (web.gpu.GPUFilterMode)?

    /** Mipmap filter. Defaults to linear when mipmaps are generated. */

    var mipmapFilter: (web.gpu.GPUMipmapFilterMode)?
}
