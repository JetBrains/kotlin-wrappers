// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Options accepted by `createSpriteRenderer`. */

external interface SpriteRendererOptions {
    /** Layers to draw, in registration order. The renderer also re-sorts internally each frame. */

    var layers: js.array.ReadonlyArray<Sprite2DLayer>

    /** Default true. Set false for HUD overlays so the sprite pass preserves existing scene color. */

    var clear: Boolean?

    /** Default `{ r: 0, g: 0, b: 0, a: 1 }`. */

    var clearValue: (web.gpu.GPUColorDict)?
}
