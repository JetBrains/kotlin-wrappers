// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create an `EffectRenderer` that draws `effect` as a fullscreen pass to the
 * swapchain each frame. The renderer owns a swapchain `RenderTarget` and
 * implements `RenderingContext` directly — no `SceneContext` is needed.
 *
 * Call `registerEffectRenderer` to start rendering, `unregisterEffectRenderer`
 * to pause, and `disposeEffectRenderer` to free GPU resources.
 */

external fun createEffectRenderer(
    surface: SurfaceContext,
    effect: EffectWrapper,
    options: EffectRendererOptions? = definedExternally,
): EffectRenderer
