// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Plays a frame animation on a 2D sprite addressed by its stable handle.
 * The handle is resolved each tick, so the animation survives swap-remove reindexing.
 * @param manager - Animation manager that drives the playback.
 * @param handle - Stable handle of the sprite to animate.
 * @param from - First frame index of the range.
 * @param to - Last frame index of the range.
 * @param loop - When `true`, the animation restarts after reaching `to`.
 * @param delayMs - Delay in milliseconds between frame steps.
 * @param options - Optional end callback and removal behaviour.
 * @returns The created sprite frame animation.
 */

external fun playSprite2DAnimation(
    manager: SpriteAnimationManager,
    handle: Sprite2DHandle,
    from: Double,
    to: Double,
    loop: Boolean,
    delayMs: Double,
    options: PlaySpriteAnimationOptions? = definedExternally,
): SpriteFrameAnimation
