// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options accepted by `createSpriteRenderer`. */

@JsPlainObject
external interface SpriteRendererOptions {
    /** Layers to draw, in registration order. The renderer also re-sorts internally each frame. */

    var layers: js.array.ReadonlyArray<Sprite2DLayer>

    /** Default true. Set false for HUD overlays so the sprite pass preserves existing scene color. */

    var clear: Boolean?

    /** Default `{ r: 0, g: 0, b: 0, a: 1 }`. */

    var clearValue: (web.gpu.GPUColorDict)?
}
