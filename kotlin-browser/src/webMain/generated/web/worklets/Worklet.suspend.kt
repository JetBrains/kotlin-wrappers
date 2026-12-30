// Automatically generated - do not modify!

package web.worklets

import js.promise.await
import web.errors.DOMExceptionType.AbortError
import web.errors.DOMExceptionType.SyntaxError
import web.errors.JsThrows
import web.url.URL

/**
 * The **`addModule()`** method of the Worklet interface loads the module in the given JavaScript file and adds it to the current Worklet.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet/addModule)
 */
@JsThrows(AbortError::class)
@JsThrows(SyntaxError::class)
suspend inline fun <M : WorkletModule> Worklet<M>.addModule(
    moduleURL: String,
) {
    addModuleAsync(
        moduleURL = moduleURL,
    ).await()
}

/**
 * The **`addModule()`** method of the Worklet interface loads the module in the given JavaScript file and adds it to the current Worklet.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet/addModule)
 */
@JsThrows(AbortError::class)
@JsThrows(SyntaxError::class)
suspend inline fun <M : WorkletModule> Worklet<M>.addModule(
    moduleURL: String,
    options: WorkletOptions,
) {
    addModuleAsync(
        moduleURL = moduleURL,
        options = options,
    ).await()
}

/**
 * The **`addModule()`** method of the Worklet interface loads the module in the given JavaScript file and adds it to the current Worklet.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet/addModule)
 */
@JsThrows(AbortError::class)
@JsThrows(SyntaxError::class)
suspend inline fun <M : WorkletModule> Worklet<M>.addModule(
    moduleURL: URL,
) {
    addModuleAsync(
        moduleURL = moduleURL,
    ).await()
}

/**
 * The **`addModule()`** method of the Worklet interface loads the module in the given JavaScript file and adds it to the current Worklet.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Worklet/addModule)
 */
@JsThrows(AbortError::class)
@JsThrows(SyntaxError::class)
suspend inline fun <M : WorkletModule> Worklet<M>.addModule(
    moduleURL: URL,
    options: WorkletOptions,
) {
    addModuleAsync(
        moduleURL = moduleURL,
        options = options,
    ).await()
}

@JsThrows(AbortError::class)
@JsThrows(SyntaxError::class)
suspend inline fun <M : WorkletModule> Worklet<M>.addModule(
    module: M,
) {
    addModuleAsync(
        module = module,
    ).await()
}

@JsThrows(AbortError::class)
@JsThrows(SyntaxError::class)
suspend inline fun <M : WorkletModule> Worklet<M>.addModule(
    module: M,
    options: WorkletOptions,
) {
    addModuleAsync(
        module = module,
        options = options,
    ).await()
}
