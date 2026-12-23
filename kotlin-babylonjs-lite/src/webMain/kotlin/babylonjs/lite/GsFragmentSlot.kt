// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Names of the WGSL slots a `GsShaderFragment` may inject into the
 *  Gaussian-splat shaders. Markers in the WGSL source look like
 *  `\/ *GS_FRAGMENT_MAIN_END*\/` — valid comments when no plugin is present. */

@JsUnion
sealed /* union */
external interface GsFragmentSlot

inline val GsFragmentSlot.Companion.GS_FRAGMENT_DEFINITIONS: GsFragmentSlot
    get() = unsafeCast("GS_FRAGMENT_DEFINITIONS")

inline val GsFragmentSlot.Companion.GS_FRAGMENT_MAIN_BEGIN: GsFragmentSlot
    get() = unsafeCast("GS_FRAGMENT_MAIN_BEGIN")

inline val GsFragmentSlot.Companion.GS_FRAGMENT_BEFORE_FRAGCOLOR: GsFragmentSlot
    get() = unsafeCast("GS_FRAGMENT_BEFORE_FRAGCOLOR")

inline val GsFragmentSlot.Companion.GS_FRAGMENT_MAIN_END: GsFragmentSlot
    get() = unsafeCast("GS_FRAGMENT_MAIN_END")

