// Automatically generated - do not modify!

package web.gpu

import js.promise.await

/**
 * The **`mapAsync()`** method of the GPUBuffer interface maps the specified range of the GPUBuffer. It returns a Promise that resolves when the GPUBuffer's content is ready to be accessed. While the GPUBuffer is mapped it cannot be used in any GPU commands.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUBuffer/mapAsync)
 */
suspend inline fun GPUBuffer.map(
    mode: GPUMapMode,
) {
    mapAsync(
        mode = mode,
    ).await()
}

/**
 * The **`mapAsync()`** method of the GPUBuffer interface maps the specified range of the GPUBuffer. It returns a Promise that resolves when the GPUBuffer's content is ready to be accessed. While the GPUBuffer is mapped it cannot be used in any GPU commands.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUBuffer/mapAsync)
 */
suspend inline fun GPUBuffer.map(
    mode: GPUMapMode,
    offset: GPUSize64,
) {
    mapAsync(
        mode = mode,
        offset = offset,
    ).await()
}

/**
 * The **`mapAsync()`** method of the GPUBuffer interface maps the specified range of the GPUBuffer. It returns a Promise that resolves when the GPUBuffer's content is ready to be accessed. While the GPUBuffer is mapped it cannot be used in any GPU commands.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUBuffer/mapAsync)
 */
suspend inline fun GPUBuffer.map(
    mode: GPUMapMode,
    offset: GPUSize64,
    size: GPUSize64,
) {
    mapAsync(
        mode = mode,
        offset = offset,
        size = size,
    ).await()
}
