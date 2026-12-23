// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Compiles a set of track definitions into a reusable {@link PropertyAnimationClip}.
 *  @param name - Clip name.
 *  @param tracks - One or more track definitions; their keyframes are sorted and baked into samplers.
 *  @param options - Optional default frame rate.
 *  @returns The compiled clip, with its duration set to the longest track.
 *  @throws If no tracks are provided. */

external fun createPropertyAnimationClip(
    name: String,
    tracks: js.array.ReadonlyArray<PropertyAnimationTrackOptions>,
    options: PropertyAnimationClipOptions? = definedExternally,
): PropertyAnimationClip
