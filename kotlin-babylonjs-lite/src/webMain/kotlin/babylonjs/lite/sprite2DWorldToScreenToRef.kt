// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Project a world-space point through `view` into the layer's logical backing-store screen space.
 * A non-full render-pass viewport is applied after this transform; see {@link sprite2DScreenToWorldToRef}.
 */

external fun <T : Vec2> sprite2DWorldToScreenToRef(view: Sprite2DView, worldX: Double, worldY: Double, result: T): T
