// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Unproject a point from the layer's logical backing-store screen space into world space.
 * For a depth-hosted layer under a non-full camera viewport, remap absolute framebuffer
 * coordinates from the resolved camera viewport into the full render-target dimensions first.
 */

external fun <T : Vec2> sprite2DScreenToWorldToRef(view: Sprite2DView, screenX: Double, screenY: Double, result: T): T
