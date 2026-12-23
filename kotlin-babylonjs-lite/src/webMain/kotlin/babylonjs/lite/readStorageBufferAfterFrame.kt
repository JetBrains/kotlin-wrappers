// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Read storage data after the active frame submits, or immediately when outside a frame. */

external fun readStorageBufferAfterFrame(
    buffer: StorageBuffer,
    byteOffset: Double? = definedExternally,
    byteLength: Double? = definedExternally,
    noDelay: Boolean? = definedExternally,
): js.promise.Promise<js.buffer.ArrayBuffer>
