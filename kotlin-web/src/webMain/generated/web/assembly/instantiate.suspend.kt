// Automatically generated - do not modify!

package web.assembly

import js.buffer.AllowSharedBufferSource
import js.promise.await

suspend inline fun instantiate(
    bytes: AllowSharedBufferSource,
): WebAssemblyInstantiatedSource {
    return instantiateAsync(
        bytes = bytes,
    ).await()
}

suspend inline fun instantiate(
    bytes: AllowSharedBufferSource,
    importObject: Imports,
): WebAssemblyInstantiatedSource {
    return instantiateAsync(
        bytes = bytes,
        importObject = importObject,
    ).await()
}

suspend inline fun instantiate(
    bytes: AllowSharedBufferSource,
    importObject: Imports,
    options: WebAssemblyCompileOptions?,
): WebAssemblyInstantiatedSource {
    return instantiateAsync(
        bytes = bytes,
        importObject = importObject,
        options = options,
    ).await()
}
