// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Animates `group`'s blend weight toward `options.to` over `options.durationMs`.
 *
 *  Only schedules the weight tween — it does NOT enable blending. The caller must have enabled
 *  the appropriate mixer (`enableAnimationBlending` for skeletal/glTF groups, or
 *  `enablePropertyAnimationBlending` for property groups); if none is enabled the weight still
 *  tweens but no pose is blended.
 *  @throws If `to`/`from` are outside `[0, 1]` or the duration is not a finite positive number. */

external fun fadeAnimationWeight(manager: AnimationManager, group: AnimationGroup, options: FadeAnimationWeightOptions)
