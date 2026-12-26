// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Latest per-task GPU timing snapshot for an engine. */

@JsPlainObject
external interface RenderTaskGpuTimings {
    /** `unsupported` when the WebGPU device lacks `timestamp-query`; `pending` until the first readback lands. */

    val status: RenderTaskGpuTimingStatus

    /** Whether this engine's device exposes WebGPU timestamp queries. */

    val supported: Boolean

    /** Whether task timing is currently enabled and recording future frames. */

    val enabled: Boolean

    /** Monotonic profiler frame index for the snapshot. `0` means no measured frame has completed yet. */

    val frameIndex: Double

    /** Measured tasks in frame execution order. Empty until `status === "available"`.
     * Tasks that issue no render or compute pass are omitted because standard WebGPU timestamps attach to passes. */

    val tasks: js.array.ReadonlyArray<RenderTaskGpuTiming>

    /** Nested GPU intervals, excluded from `tasks` to avoid double-counting. Absent when none were recorded. */

    val scopes: (js.array.ReadonlyArray<RenderTaskGpuTiming>)?

    /** Elapsed GPU time from the earliest measured task begin to the latest measured task end.
     * Task intervals may overlap on the GPU, so summing `tasks[].durationMs` can overcount this total. */

    val totalDurationMs: Double

    /** Number of tasks skipped in that frame because the profiler's query-set capacity was exceeded. */

    val droppedTaskCount: Double

    /** Number of nested scopes skipped for query capacity, when nonzero. */

    val droppedScopeCount: Double?

    /** Readback failure message when `status === "error"`. */

    val error: String?
}
