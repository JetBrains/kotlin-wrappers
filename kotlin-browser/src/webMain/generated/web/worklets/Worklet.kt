// Automatically generated - do not modify!

package web.worklets

import js.promise.Promise
import js.void.Void
import web.errors.DOMExceptionType.AbortError
import web.errors.DOMExceptionType.SyntaxError
import web.errors.JsThrows
import web.url.URL

/**
 * The **`Worklet`** interface is a lightweight version of Web Workers and gives developers access to low-level parts of the rendering pipeline.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet)
 */
open external class Worklet<in M : WorkletModule>
private constructor() {
    /**
     * The **`addModule()`** method of the Worklet interface loads the module in the given JavaScript file and adds it to the current Worklet.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet/addModule)
     */
    @JsThrows(AbortError::class)
    @JsThrows(SyntaxError::class)
    @JsName("addModule")
    open fun addModuleAsync(
        moduleURL: String,
        options: WorkletOptions = definedExternally,
    ): Promise<Void>

    /**
     * The **`addModule()`** method of the Worklet interface loads the module in the given JavaScript file and adds it to the current Worklet.
     *
     * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet/addModule)
     */
    @JsThrows(AbortError::class)
    @JsThrows(SyntaxError::class)
    @JsName("addModule")
    open fun addModuleAsync(
        moduleURL: URL,
        options: WorkletOptions = definedExternally,
    ): Promise<Void>

    @JsThrows(AbortError::class)
    @JsThrows(SyntaxError::class)
    @JsName("addModule")
    open fun addModuleAsync(
        module: M,
        options: WorkletOptions = definedExternally,
    ): Promise<Void>
}
