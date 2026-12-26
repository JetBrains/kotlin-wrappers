// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A compiled animation track: a sampler plus the metadata needed to evaluate and write its property. */

@JsPlainObject
external interface PropertyAnimationTrack {
    val path: String
    val sampler: AnimationSampler
    val stride: Double
    val quaternion: Boolean
    val easing: AnimationEasing?
}
