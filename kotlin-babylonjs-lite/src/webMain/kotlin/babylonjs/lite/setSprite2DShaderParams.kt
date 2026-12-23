// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Set the user `fx.params` vec4 fed to this layer's custom shader (`createSprite2DCustomShader`)
 * each frame. No visual effect unless the layer was created with a `customShader`. Read in WGSL
 * as `fx.params`. Mutates in place; the renderer re-uploads the small FX UBO next frame.
 */

external fun setSprite2DShaderParams(
    layer: Sprite2DLayer,
    params: js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>,
)
