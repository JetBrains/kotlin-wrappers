// Automatically generated - do not modify!

package web.assembly

import js.promise.Promise
import web.http.Response

/**
 * [MDN Reference](https://developer.mozilla.org/docs/WebAssembly/Reference/JavaScript_interface/instantiateStreaming_static)
 */
@JsQualifier("WebAssembly")
@JsName("instantiateStreaming")
external fun instantiateStreamingAsync(
    source: Response,
    importObject: Imports = definedExternally,
    options: WebAssemblyCompileOptions? = definedExternally,
): Promise<WebAssemblyInstantiatedSource>
