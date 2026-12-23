// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Whether the mask retains (keeps animating) the given target name.
 *
 * Mirrors Babylon.js `AnimationGroupMask.retainsTarget`: in Include mode a name is
 * retained when it is listed; in Exclude mode a name is retained when it is NOT listed.
 * A disabled mask retains every name.
 * @param mask - The mask to query.
 * @param name - The target (node/bone) name to test.
 * @returns True if a target with this name should animate, false if it is masked out.
 */

external fun animationGroupMaskRetainsTarget(mask: AnimationGroupMask, name: String): Boolean
