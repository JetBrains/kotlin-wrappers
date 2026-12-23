// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Sampler layout type used by compute binding validation. */

@JsUnion
sealed /* union */
external interface ComputeSamplerType

inline val ComputeSamplerType.Companion.filtering: ComputeSamplerType
    get() = unsafeCast("filtering")

inline val ComputeSamplerType.Companion.nonFiltering: ComputeSamplerType
    get() = unsafeCast("non-filtering")

inline val ComputeSamplerType.Companion.comparison: ComputeSamplerType
    get() = unsafeCast("comparison")

