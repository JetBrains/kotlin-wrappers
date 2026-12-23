// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Sampler / format overrides for `createTexture3DFromPixels()`. */

external interface PixelsTexture3DOptions {
    /** Address mode U/V/W. Default 'clamp-to-edge' (the right choice for a colour LUT — the cube edges
     *  must not wrap). */

    var addressMode: (web.gpu.GPUAddressMode)?

    /** Min/mag filter. Default 'linear' so a colour-grading LUT interpolates trilinearly in one sample. */

    var filter: (web.gpu.GPUFilterMode)?

    /** Use sRGB format (rgba8unorm-srgb). Leave false for a linear/display LUT. Default false. */

    var srgb: Boolean?
}
