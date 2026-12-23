// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Attaches a manager to a scene's before-render hooks so its animations advance each frame.
 * @param scene - Scene whose render loop drives the manager.
 * @param manager - Sprite animation manager to attach.
 * @returns A binding that detaches the manager when disposed.
 * @throws If the manager is already running or attached elsewhere.
 */

external fun attachSpriteAnimationsToScene(scene: SceneContext, manager: SpriteAnimationManager): SpriteAnimationBinding
