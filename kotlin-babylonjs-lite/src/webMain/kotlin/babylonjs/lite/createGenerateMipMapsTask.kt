// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a task that records prepared mipmap blits into the current frame encoder. */

external fun <T : JsAny /* RenderTarget | Texture2D */> createGenerateMipMapsTask(
    config: GenerateMipMapsTaskConfig<T>,
    engine: EngineContext,
    scene: SceneContext? = definedExternally,
): GenerateMipMapsTask<T>
