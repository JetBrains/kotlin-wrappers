// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Availability / lifecycle state for per-frame-graph-task GPU timings. */

@JsUnion
sealed /* union */
external interface RenderTaskGpuTimingStatus

inline val RenderTaskGpuTimingStatus.Companion.unsupported: RenderTaskGpuTimingStatus
    get() = unsafeCast("unsupported")

inline val RenderTaskGpuTimingStatus.Companion.disabled: RenderTaskGpuTimingStatus
    get() = unsafeCast("disabled")

inline val RenderTaskGpuTimingStatus.Companion.pending: RenderTaskGpuTimingStatus
    get() = unsafeCast("pending")

inline val RenderTaskGpuTimingStatus.Companion.available: RenderTaskGpuTimingStatus
    get() = unsafeCast("available")

inline val RenderTaskGpuTimingStatus.Companion.error: RenderTaskGpuTimingStatus
    get() = unsafeCast("error")

