// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Push pixels into a {@link createDynamicTexture} texture from an external-image
 * source — a canvas (`HTMLCanvasElement` / `OffscreenCanvas`), `ImageBitmap`,
 * `ImageData`, `HTMLImageElement`, `HTMLVideoElement`, or `VideoFrame`. All of
 * these are accepted directly by WebGPU's `copyExternalImageToTexture`, so this
 * is a single GPU copy with no CPU readback. If the texture was created with
 * mipmaps, its mip chain is regenerated after upload.
 *
 * @param engine - Engine context.
 * @param tex - Target texture (from {@link createDynamicTexture}).
 * @param source - A WebGPU external-image source sized `tex.width`×`tex.height`.
 * @param opts - Flip-Y / premultiply overrides.
 */

external fun updateDynamicTexture(
    engine: EngineContext,
    tex: DynamicTexture2D,
    source: web.gpu.GPUCopyExternalImageSource,
    opts: DynamicTextureUpdateOptions? = definedExternally,
)
