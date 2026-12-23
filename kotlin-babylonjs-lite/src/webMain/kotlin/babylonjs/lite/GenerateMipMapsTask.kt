// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Regenerate an existing texture's mip chain in place without taking texture ownership. */

external interface GenerateMipMapsTask<T : JsAny /* RenderTarget | Texture2D */> : Task {
    var targetTexture: T

    /** Downsampling kernel, read when the frame graph is built. Default: the 2×2 box. */

    var filter: MipmapFilter?
    val outputTexture: T
}
