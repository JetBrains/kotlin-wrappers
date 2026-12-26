// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Sampler-space components at a time in seconds. Cubic tangents are derivatives per second. */

@JsPlainObject
external interface AnimationCurveKey {
    val time: Double
    val value: js.array.ReadonlyArray<JsNumber>
    val inTangent: (js.array.ReadonlyArray<JsNumber>)?
    val outTangent: (js.array.ReadonlyArray<JsNumber>)?
}
