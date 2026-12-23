// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create an {@link AnimationGroupMask}.
 * @param names - Target names listed by the mask (copied). Defaults to empty.
 * @param mode - Include (only listed names animate) or Exclude (all but listed names animate).
 *               Defaults to {@link AnimationGroupMaskMode.Include}.
 * @returns A new mask. Assign it to `animationGroup.mask`.
 */

external fun createAnimationGroupMask(
    names: (js.array.ReadonlyArray<JsString>)? = definedExternally,
    mode: AnimationGroupMaskMode? = definedExternally,
): AnimationGroupMask
