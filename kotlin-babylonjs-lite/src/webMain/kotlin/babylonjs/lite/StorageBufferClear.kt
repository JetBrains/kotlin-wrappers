// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A writable storage-buffer range zeroed by a storage-buffer clear task. */

external interface StorageBufferClear {
    val buffer: StorageBuffer

    /** Defaults to 0. Must be a multiple of 4. */

    val byteOffset: Double?

    /** Defaults to the rest of the buffer. Must be a multiple of 4. */

    val byteLength: Double?
}
