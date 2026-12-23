// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Attaches a spatial sound/bus — or the engine's listener — to a world
 * transform. The position/rotation follow the target on each
 * {@link updateSpatialAudio} (or auto-update) tick.
 * @param target - A `StaticSound`, `AudioBus`, or the `AudioEngine` (listener).
 * @param worldTarget - The transform to follow.
 * @param type - Which transform components to follow. Defaults to `"positionAndRotation"`.
 */

external fun attachSpatialTarget(
    target: JsAny, /* AudioGraphHost | AudioEngine */
    worldTarget: SpatialTarget,
    type: SpatialAttachmentType? = definedExternally,
)
