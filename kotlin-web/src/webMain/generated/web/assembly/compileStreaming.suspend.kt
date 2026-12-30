// Automatically generated - do not modify!

package web.assembly

import js.promise.await
import web.http.Response

suspend inline fun compileStreaming(
    source: Response,
): Module {
    return compileStreamingAsync(
        source = source,
    ).await()
}

suspend inline fun compileStreaming(
    source: Response,
    options: WebAssemblyCompileOptions?,
): Module {
    return compileStreamingAsync(
        source = source,
        options = options,
    ).await()
}
