// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Read detached keyframe snapshots from a glTF or property animation group.
 * Tracks match the order of `group.targetedAnimations`. Times are seconds and
 * values (including cubic tangents) are in the runtime sampler's component space.
 * @throws If the group has no supported samplers or contains malformed data. */

external fun getAnimationGroupTracks(group: AnimationGroup): js.array.ReadonlyArray<AnimationCurveTrack>
