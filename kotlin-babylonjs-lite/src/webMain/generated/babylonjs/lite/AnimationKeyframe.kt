// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single keyframe on a property animation track. Supply exactly one of `time` (seconds) or `frame`. */

@JsPlainObject
external interface AnimationKeyframe {
    val time: Double?
    val frame: Double?
    val value: AnimationKeyframeValue
}
