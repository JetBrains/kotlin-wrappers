// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `loadSpriteAtlas`. PR 1 supports the `gridSize` path only. */

@JsPlainObject
external interface LoadAtlasOptions {
    /** Grid cell size `[w, h]` in pixels. Required in PR 1. */

    var gridSize: (js.array.Tuple2<JsNumber, JsNumber>)?

    /** Reserved for future PR — TexturePacker-style JSON. Throws if used in PR 1. */

    var metadataUrl: String?
    var sampling: SpriteSampling?

    /** Marks the atlas as carrying premultiplied RGBA so the renderer picks the
     *  premultiplied blend pipeline (`srcFactor: ONE`). Default `false` — matches
     *  the bits PNG decoding produces. Set together with `premultiplyOnLoad: true`
     *  for mathematically correct soft edges. Setting this `true` without
     *  `premultiplyOnLoad: true` is only correct if the source image is *already*
     *  premultiplied on disk (e.g. produced by a build step). */

    var premultipliedAlpha: Boolean?

    /** Tell the texture loader to premultiply alpha at decode time
     *  (`createImageBitmap({ premultiplyAlpha: "premultiply" })`). Default `false`.
     *  Pair with `premultipliedAlpha: true` for the premultiplied blend pipeline. */

    var premultiplyOnLoad: Boolean?
    var textureOptions: Texture2DOptions?
}
