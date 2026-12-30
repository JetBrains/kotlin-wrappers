// Automatically generated - do not modify!

package web.gpu

import js.promise.await

/**
 * The **`requestAdapter()`** method of the GPU interface returns a Promise that fulfills with a GPUAdapter object instance. From this you can request a GPUDevice, adapter info, features, and limits.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPU/requestAdapter)
 */
suspend inline fun GPU.requestAdapter(): GPUAdapter? {
    return requestAdapterAsync().await()
}

/**
 * The **`requestAdapter()`** method of the GPU interface returns a Promise that fulfills with a GPUAdapter object instance. From this you can request a GPUDevice, adapter info, features, and limits.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPU/requestAdapter)
 */
suspend inline fun GPU.requestAdapter(options: GPURequestAdapterOptions): GPUAdapter? {
    return requestAdapterAsync(
        options = options,
    ).await()
}
