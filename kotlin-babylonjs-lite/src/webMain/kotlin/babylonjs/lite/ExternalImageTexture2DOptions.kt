// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Sampler, format, upload, and downscaling options for {@link createTexture2DFromExternalImage}. */

external interface ExternalImageTexture2DOptions : Texture2DOptions {
    /** Downscale when the larger source dimension exceeds this positive integer.
     *  Aspect ratio is preserved and smaller sources are never enlarged. */

    var maxDimension: Double?
}
