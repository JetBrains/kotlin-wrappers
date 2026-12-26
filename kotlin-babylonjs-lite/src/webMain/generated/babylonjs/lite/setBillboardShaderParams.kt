// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Set the custom-shader `fx.params` vec4 for a billboard system created with a `customShader`.
 * No-op effect on systems without one (the value is simply stored). Read in WGSL as `fx.params`.
 */

external fun setBillboardShaderParams(
    system: BillboardSpriteSystem<BillboardOrientation>,
    params: js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>,
)
