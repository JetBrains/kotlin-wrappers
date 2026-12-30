// Automatically generated - do not modify!

package web.gpu

import js.promise.await

/**
 * The **`getCompilationInfo()`** method of the GPUShaderModule interface returns a Promise that fulfills with a GPUCompilationInfo object containing messages generated during the GPUShaderModule's compilation.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/GPUShaderModule/getCompilationInfo)
 */
suspend inline fun GPUShaderModule.getCompilationInfo(): GPUCompilationInfo {
    return getCompilationInfoAsync().await()
}
