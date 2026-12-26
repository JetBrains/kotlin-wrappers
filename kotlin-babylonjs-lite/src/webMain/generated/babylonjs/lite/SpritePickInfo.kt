// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of a successful {@link pickSprite2D} hit. */

@JsPlainObject
external interface SpritePickInfo {
    /** The layer that owns the hit sprite. */

    var layer: Sprite2DLayer

    /** Index-API slot of the hit sprite within `layer` (the value returned by `addSprite2DIndex`). */

    var spriteIndex: Double

    /**
     * Sprite-local hit coordinate in `[0, 1]`: `(0, 0)` is the quad's first corner and `(1, 1)`
     * the opposite one, corrected for the layer's pivot and the sprite's rotation. It equals the
     * within-quad UV fraction at the hit point, so a caller can map it to a frame-relative texel.
     */

    var u: Double
    var v: Double
}
