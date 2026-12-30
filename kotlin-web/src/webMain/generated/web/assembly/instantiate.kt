// Automatically generated - do not modify!

package web.assembly

import js.buffer.AllowSharedBufferSource
import js.promise.Promise

/**
 * [MDN Reference](https://developer.mozilla.org/docs/WebAssembly/Reference/JavaScript_interface/instantiate_static)
 */
@JsQualifier("WebAssembly")
@JsName("instantiate")
external fun instantiateAsync(
    bytes: AllowSharedBufferSource,
    importObject: Imports = definedExternally,
    options: WebAssemblyCompileOptions? = definedExternally,
): Promise<WebAssemblyInstantiatedSource>
