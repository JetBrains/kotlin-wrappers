// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Errors raised by the GPU commands that {@link captureEngineGpuErrors} issued, plus the callback's result. */

@JsPlainObject
external interface EngineGpuErrorCapture<T : JsAny?> {
    /** Value returned by the captured callback. */

    val value: T

    /** First validation error, or null. */

    val validationError: (web.gpu.GPUError)?

    /** First out-of-memory error, e.g. a failed buffer allocation, or null. */

    val outOfMemoryError: (web.gpu.GPUError)?

    /** First internal error, or null. */

    val internalError: (web.gpu.GPUError)?
}
