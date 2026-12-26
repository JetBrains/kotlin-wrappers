// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** User-facing animation group — one per animation clip. Pure state. */

@JsPlainObject
external interface AnimationGroup {
    /** Name of this animation. */

    val name: String

    /** Duration in seconds. */

    val duration: Double

    /** Frame rate used by goToFrame(). */

    val frameRate: Double?

    /** True if currently playing. */

    var isPlaying: Boolean

    /** Current playback time in seconds. */

    var currentTime: Double

    /** Lightweight list of targets affected by this group. */

    val targetedAnimations: js.array.ReadonlyArray<TargetedAnimation>

    /** User metadata bag. */

    var metadata: LiteMetadata?

    /** Playback speed multiplier (default 1). */

    var speedRatio: Double

    /** Whether animation loops (default true). */

    var loopAnimation: Boolean

    /** Weighted contribution used by AnimationManager mixing (default 1). */

    var weight: Double

    /** Optional include/exclude target-name mask. When set, only targets the mask retains
     *  animate; masked-out targets stay at their bind/rest pose. Matched by glTF node /
     *  bone name. See {@link createAnimationGroupMask}. To update an active mask, change
     *  its `mode`/`disabled`, replace its `names` array, or reassign `group.mask`;
     *  in-place same-length edits of `names` are not picked up. */

    var mask: AnimationGroupMask?
}
