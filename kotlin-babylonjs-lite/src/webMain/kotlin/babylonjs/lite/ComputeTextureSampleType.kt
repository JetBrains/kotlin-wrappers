// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Sample type declared for a 2D texture binding. */

@JsUnion
sealed /* union */
external interface ComputeTextureSampleType

inline val ComputeTextureSampleType.Companion.float: ComputeTextureSampleType
    get() = unsafeCast("float")

inline val ComputeTextureSampleType.Companion.unfilterableFloat: ComputeTextureSampleType
    get() = unsafeCast("unfilterable-float")

inline val ComputeTextureSampleType.Companion.depth: ComputeTextureSampleType
    get() = unsafeCast("depth")

inline val ComputeTextureSampleType.Companion.sint: ComputeTextureSampleType
    get() = unsafeCast("sint")

inline val ComputeTextureSampleType.Companion.uint: ComputeTextureSampleType
    get() = unsafeCast("uint")

