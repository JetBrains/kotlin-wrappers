// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Play a frame animation against a raw Sprite2D slot index.
 *
 * This is the zero-handle, slot-based path for structurally stable layers.
 * If the slot is swap-removed externally, the animation follows whatever
 * sprite later occupies the same index. Use `playSprite2DAnimation` with a
 * handle when animation must track a stable sprite identity across removals.
 */

external fun playSprite2DIndexAnimation(
    manager: SpriteAnimationManager,
    layer: Sprite2DLayer,
    index: Double,
    from: Double,
    to: Double,
    loop: Boolean,
    delayMs: Double,
    options: PlaySpriteAnimationOptions? = definedExternally,
): SpriteFrameAnimation
