// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Fixed spatial sampling presets, independent of temporal history and resolution. */

@JsUnion
sealed /* union */
external interface SsaoQuality

inline val SsaoQuality.Companion.low: SsaoQuality
    get() = unsafeCast("low")

inline val SsaoQuality.Companion.medium: SsaoQuality
    get() = unsafeCast("medium")

inline val SsaoQuality.Companion.high: SsaoQuality
    get() = unsafeCast("high")

inline val SsaoQuality.Companion.ultra: SsaoQuality
    get() = unsafeCast("ultra")

