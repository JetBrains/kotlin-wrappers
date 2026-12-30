// Automatically generated - do not modify!

package web.assembly

import js.buffer.AllowSharedBufferSource
import js.promise.Promise

/**
 * [MDN Reference](https://developer.mozilla.org/docs/WebAssembly/Reference/JavaScript_interface/compile_static)
 */
@JsQualifier("WebAssembly")
@JsName("compile")
external fun compileAsync(
    bytes: AllowSharedBufferSource,
    options: WebAssemblyCompileOptions? = definedExternally,
): Promise<Module>
