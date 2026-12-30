// Automatically generated - do not modify!

package web.assembly

import js.buffer.AllowSharedBufferSource
import js.promise.await

suspend inline fun compile(
    bytes: AllowSharedBufferSource,
): Module {
    return compileAsync(
        bytes = bytes,
    ).await()
}

suspend inline fun compile(
    bytes: AllowSharedBufferSource,
    options: WebAssemblyCompileOptions?,
): Module {
    return compileAsync(
        bytes = bytes,
        options = options,
    ).await()
}
