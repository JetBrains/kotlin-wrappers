// Automatically generated - do not modify!

package web.gpu

import js.promise.await
import web.errors.DOMExceptionType.OperationError
import web.errors.JsThrows

/**
 * The **`requestDevice()`** method of the GPUAdapter interface returns a Promise that fulfills with a GPUDevice object, which is the primary interface for communicating with the GPU.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUAdapter/requestDevice)
 */
@JsThrows(OperationError::class)
suspend inline fun GPUAdapter.requestDevice(): GPUDevice {
    return requestDeviceAsync().await()
}

/**
 * The **`requestDevice()`** method of the GPUAdapter interface returns a Promise that fulfills with a GPUDevice object, which is the primary interface for communicating with the GPU.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUAdapter/requestDevice)
 */
@JsThrows(OperationError::class)
suspend inline fun GPUAdapter.requestDevice(descriptor: GPUDeviceDescriptor): GPUDevice {
    return requestDeviceAsync(
        descriptor = descriptor,
    ).await()
}
