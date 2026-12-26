// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Attaches a manager to a sprite renderer's update hooks so its animations advance each frame.
 * @param renderer - Sprite renderer whose update loop drives the manager.
 * @param manager - Sprite animation manager to attach.
 * @returns A binding that detaches the manager when disposed.
 * @throws If the manager is already running or attached elsewhere.
 */

external fun attachSpriteAnimationsToRenderer(
    renderer: SpriteRenderer,
    manager: SpriteAnimationManager,
): SpriteAnimationBinding
