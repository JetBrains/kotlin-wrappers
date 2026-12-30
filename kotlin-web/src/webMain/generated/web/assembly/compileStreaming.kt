// Automatically generated - do not modify!

package web.assembly

import js.promise.Promise
import web.http.Response

/**
 * [MDN Reference](https://developer.mozilla.org/docs/WebAssembly/Reference/JavaScript_interface/compileStreaming_static)
 */
@JsQualifier("WebAssembly")
@JsName("compileStreaming")
external fun compileStreamingAsync(
    source: Response,
    options: WebAssemblyCompileOptions? = definedExternally,
): Promise<Module>
