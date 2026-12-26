// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Cross-fades from `fromGroup` to `toGroup`, fading the first to weight 0 and the second to `options.toWeight` (default 1).
 *  Requires blending to be enabled on `manager` (see {@link fadeAnimationWeight}). */

external fun crossFadeAnimationGroups(
    manager: AnimationManager,
    fromGroup: AnimationGroup,
    toGroup: AnimationGroup,
    options: CrossFadeAnimationGroupsOptions,
)
