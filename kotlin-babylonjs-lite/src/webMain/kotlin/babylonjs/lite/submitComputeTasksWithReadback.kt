// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Submit recorded compute tasks and read back an aligned range of a writable storage buffer in the same
 * command buffer: the result of `submitComputeTasks` followed by `readStorageBuffer`, without a second
 * submission. The buffer's lazily reused readback staging allocation is shared with `readStorageBuffer`.
 * An invalid request, a task that cannot be submitted, or a pending readback of the same buffer rejects
 * before anything is submitted. The range is copied even when no task is enabled. As with
 * `readStorageBuffer`, GPU validation of the submission is asynchronous: if WebGPU rejects it, mapping still
 * succeeds and returns the staging allocation's previous contents. Callers that must not consume such bytes
 * start it inside a synchronous `captureEngineGpuErrors` callback that observes the promise and returns a
 * non-thenable, then discard the result when an error is captured (see `docs/lite/architecture/54-compute.md`).
 * A staging copy whose mapping fails is evicted and destroyed, so the next read allocates a fresh one.
 */

external fun submitComputeTasksWithReadback(
    tasks: js.array.ReadonlyArray<ComputeTask>,
    buffer: StorageBuffer,
    byteOffset: Double? = definedExternally,
    byteLength: Double? = definedExternally,
): js.promise.Promise<js.buffer.ArrayBuffer>
