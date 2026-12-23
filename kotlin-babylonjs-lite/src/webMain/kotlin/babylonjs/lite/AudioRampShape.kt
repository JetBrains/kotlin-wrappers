// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * Audio parameter ramping — faithful port of Babylon.js AudioV2
 * `audioUtils._GetAudioParamCurveValues` + `_WebAudioParameterComponent`,
 * re-shaped to pure functions + a small pure-state wrapper.
 *
 * The exponential/logarithmic normalized curves are cached via lazy-init
 * (never at module scope) so this module has zero import-time side effects.
 * The curve math is copied verbatim from AudioV2 to preserve identical output.
 * /
/ ** Ramp shape used when changing an audio parameter (volume, pan, position…). */

@JsUnion
sealed /* union */
external interface AudioRampShape

inline val AudioRampShape.Companion.none: AudioRampShape
    get() = unsafeCast("none")

inline val AudioRampShape.Companion.linear: AudioRampShape
    get() = unsafeCast("linear")

inline val AudioRampShape.Companion.exponential: AudioRampShape
    get() = unsafeCast("exponential")

inline val AudioRampShape.Companion.logarithmic: AudioRampShape
    get() = unsafeCast("logarithmic")

