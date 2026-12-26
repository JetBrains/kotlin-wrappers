// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Inputs matching Babylon.js FrameGraphGenerateMipMapsTask, using concrete textures. */

@JsPlainObject
external interface GenerateMipMapsTaskConfig<T : JsAny /* RenderTarget | Texture2D */> {
    var name: String?
    var targetTexture: T

    /** Downsampling kernel. Default: the 2×2 box, like Babylon.js. `tentMipmapFilter` keeps levels read between texels or
     *  under camera motion free of grid artifacts and shimmer (e.g. rough screen-space reflections). */

    var filter: MipmapFilter?
}
