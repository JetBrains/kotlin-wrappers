// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a blank, immediately-sampleable `DynamicTexture2D` of `width × height`
 * whose pixels are pushed on demand with {@link updateDynamicTexture}. Reads as
 * transparent black until the first update.
 *
 * The texture is created with `TEXTURE_BINDING | COPY_DST | RENDER_ATTACHMENT`
 * usage — `copyExternalImageToTexture` (used by the update helper) requires both
 * `COPY_DST` and `RENDER_ATTACHMENT` on the destination, and the render
 * attachment is also what the mipmap-blit pass writes into.
 *
 * @param engine - Engine context.
 * @param width - Texture width in texels (\>= 1).
 * @param height - Texture height in texels (\>= 1).
 * @param options - Sampler / format / mipmap overrides.
 */

external fun createDynamicTexture(
    engine: EngineContext,
    width: Double,
    height: Double,
    options: DynamicTexture2DOptions? = definedExternally,
): DynamicTexture2D
