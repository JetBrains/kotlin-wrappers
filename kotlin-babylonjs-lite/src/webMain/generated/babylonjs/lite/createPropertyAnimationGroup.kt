// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Binds `clip` to `target`'s properties, creates a playing animation group, and attaches it to `manager`.
 *  @param manager - Animation manager that drives the resulting group.
 *  @param target - Object whose properties (resolved by each track's dotted path) are animated.
 *  @param clip - Compiled clip to play.
 *  @param options - Optional looping, speed, and play-range overrides.
 *  @returns The started animation group.
 *  @throws If the resolved play range does not have `toTime` greater than `fromTime`. */

external fun createPropertyAnimationGroup(
    manager: AnimationManager,
    target: JsAny, /* object */
    clip: PropertyAnimationClip,
    options: CreatePropertyAnimationGroupOptions? = definedExternally,
): AnimationGroup
