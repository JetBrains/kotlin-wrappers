// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Source sampling filter for a post-process pass. */

@JsUnion
sealed /* union */
external interface PostProcessSamplingMode

inline val PostProcessSamplingMode.Companion.nearest: PostProcessSamplingMode
    get() = unsafeCast("nearest")

inline val PostProcessSamplingMode.Companion.linear: PostProcessSamplingMode
    get() = unsafeCast("linear")

