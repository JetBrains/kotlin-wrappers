// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** A readback range that stays mapped, without a copy, until it is released. */

external interface MappedComputeReadback {
    /** The mapped bytes. `release` detaches this buffer, so views over it must not outlive the release. */

    val `data`: js.buffer.ArrayBuffer

    /** Unmap the range and let the storage buffer be read again. Repeated calls are no-ops. */

    fun release()
}
