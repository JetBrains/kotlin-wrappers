// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Replace the ranges a storage-buffer clear task zeroes; an empty list makes it record nothing. Only writable storage
 * buffers are accepted: read-only storage keeps a CPU copy for device-loss recovery that a GPU-side clear would
 * contradict. Offsets and lengths must be multiples of 4 within the buffer; zero-length ranges are skipped.
 */

external fun setStorageBufferClearTaskRanges(task: ComputeTask, clears: js.array.ReadonlyArray<StorageBufferClear>)
