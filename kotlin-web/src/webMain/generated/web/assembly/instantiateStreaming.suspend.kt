// Automatically generated - do not modify!

package web.assembly

import js.promise.await
import web.http.Response

suspend inline fun instantiateStreaming(
    source: Response,
): WebAssemblyInstantiatedSource {
    return instantiateStreamingAsync(
        source = source,
    ).await()
}

suspend inline fun instantiateStreaming(
    source: Response,
    importObject: Imports,
): WebAssemblyInstantiatedSource {
    return instantiateStreamingAsync(
        source = source,
        importObject = importObject,
    ).await()
}

suspend inline fun instantiateStreaming(
    source: Response,
    importObject: Imports,
    options: WebAssemblyCompileOptions?,
): WebAssemblyInstantiatedSource {
    return instantiateStreamingAsync(
        source = source,
        importObject = importObject,
        options = options,
    ).await()
}
