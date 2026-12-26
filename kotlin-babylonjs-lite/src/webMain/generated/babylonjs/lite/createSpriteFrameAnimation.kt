// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a sprite frame animation and immediately shows its first frame.
 * @param target - Sprite the animation drives.
 * @param from - First frame index of the range.
 * @param to - Last frame index of the range; may be less than `from` to play in reverse.
 * @param loop - When `true`, the animation restarts after reaching `to`.
 * @param delayMs - Delay in milliseconds between frame steps.
 * @param options - Optional end callback and removal behaviour.
 * @returns The new animation, not yet attached to any manager.
 * @throws If `from` or `to` is not finite.
 */

external fun createSpriteFrameAnimation(
    target: SpriteAnimationTarget,
    from: Double,
    to: Double,
    loop: Boolean,
    delayMs: Double,
    options: PlaySpriteAnimationOptions? = definedExternally,
): SpriteFrameAnimation
