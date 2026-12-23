// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Like `submitComputeTasksWithReadback`, but resolves to the mapped staging range itself instead of a copy, so
 * large results are decoded in place. The range stays mapped until `release` is called: until then, the storage
 * buffer's next `submitComputeTasksWithReadback` or `submitComputeTasksWithMappedReadback` rejects, and its
 * `readStorageBuffer` waits for the release. Release it once the bytes are consumed, including when they are
 * discarded (for example after a captured GPU error), and also after disposing the storage buffer: disposal
 * unmaps the range but does not release it, so a `readStorageBuffer` waiting for the release settles (rejecting
 * for the disposed buffer) only once `release` is called. Validation, submission and error semantics match
 * `submitComputeTasksWithReadback`.
 * @param tasks - Recorded compute tasks to submit, in order, before the copy.
 * @param buffer - Writable storage buffer to read back.
 * @param byteOffset - Start of the range; a multiple of 4.
 * @param byteLength - Length of the range; a multiple of 4.
 * @returns The mapped range and its release function.
 */

external fun submitComputeTasksWithMappedReadback(
    tasks: js.array.ReadonlyArray<ComputeTask>,
    buffer: StorageBuffer,
    byteOffset: Double? = definedExternally,
    byteLength: Double? = definedExternally,
): js.promise.Promise<MappedComputeReadback>
