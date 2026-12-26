// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A `Sprite2DLayer` — pure data, no methods. */

@JsPlainObject
external interface Sprite2DLayer {
    val atlas: SpriteAtlas
    val depth: Sprite2DDepthMode
    val blendMode: SpriteBlendMode
    var opacity: Double
    var visible: Boolean
    var order: Double
    var view: Sprite2DView

    /** Layer-wide pivot in normalised sprite-local space; see `Sprite2DLayerOptions.pivot`. */

    var pivot: js.array.Tuple2<JsNumber, JsNumber>

    /**
     * Opt-in custom fragment shader for this layer; see `Sprite2DLayerOptions.customShader`.
     * **Absent** (not `null`) on plain layers — never default-initialized, so the always-loaded
     * path carries zero custom-shader bytes (see `sprite-fx-hook.ts`). Present only when the
     * layer was created with a `customShader`.
     */

    val customShader: Sprite2DCustomShader?

    /**
     * User `fx.params` vec4 fed to a custom shader each frame; mutate via `setSprite2DShaderParams`.
     * **Absent** on plain layers (only allocated for custom-shader layers, or lazily by the setter).
     */

    var shaderParams: (js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>)?

    /** Default NDC depth for newly added sprites; see `Sprite2DLayerOptions.layerZ`. */

    var layerZ: Double
    val count: Double
}
