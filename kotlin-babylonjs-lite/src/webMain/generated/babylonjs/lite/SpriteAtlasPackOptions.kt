// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createSpriteAtlasFromFrames`. */

@JsPlainObject
external interface SpriteAtlasPackOptions {
    /** Transparent gap (px) between packed frames; guards against bilinear bleed. Default `1`. */

    var paddingPx: Double?

    /** Shelf width (px) before wrapping to a new row. Default `1024`. */

    var maxWidthPx: Double?

    /** Min/mag filter for the packed texture. Default `"nearest"`. */

    var sampling: SpriteSampling?

    /** Pack into an sRGB texture (`rgba8unorm-srgb`) so the GPU decodes the stored
     *  sRGB-encoded RGB to linear on sample. Use when the frame pixels are sRGB color
     *  (the common case for glyph/UI atlases) and the renderer composites in linear
     *  space (i.e. an sRGB render target). Alpha is unaffected. Default `false` —
     *  raw `rgba8unorm`, matching straight-bytes blending. */

    var srgb: Boolean?
    var premultipliedAlpha: Boolean?

    /** Pre-allocate the atlas texture at this `[width, height]` regardless of initial-content
     *  size, leaving headroom for later `appendSpriteAtlasFrames` calls (which never grow the
     *  texture). Required when `sources` is empty. Defaults to the size required by the initial
     *  `sources` (no append headroom). */

    var capacityPx: (js.array.Tuple2<JsNumber, JsNumber>)?
}
