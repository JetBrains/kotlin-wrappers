// Automatically generated - do not modify!

package web.gpu

import js.promise.await

/**
 * The **`onSubmittedWorkDone()`** method of the GPUQueue interface returns a Promise that resolves when all the work submitted to the GPU via this GPUQueue at the point the method is called has been processed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUQueue/onSubmittedWorkDone)
 */
suspend inline fun GPUQueue.onSubmittedWorkDone() {
    onSubmittedWorkDoneAsync().await()
}
