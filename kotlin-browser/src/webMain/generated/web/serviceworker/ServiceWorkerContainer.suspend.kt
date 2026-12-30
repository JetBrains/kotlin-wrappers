// Automatically generated - do not modify!

package web.serviceworker

import js.array.ReadonlyArray
import js.promise.await
import web.errors.DOMExceptionType.SecurityError
import web.errors.JsThrows
import web.trustedtypes.TrustedScriptURL
import web.url.URL

/**
 * The **`getRegistration()`** method of the ServiceWorkerContainer interface gets a ServiceWorkerRegistration object whose scope URL matches the provided client URL. The method returns a Promise that resolves to a ServiceWorkerRegistration or undefined.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/getRegistration)
 */
suspend inline fun ServiceWorkerContainer.getRegistration(): ServiceWorkerRegistration? {
    return getRegistrationAsync().await()
}

/**
 * The **`getRegistration()`** method of the ServiceWorkerContainer interface gets a ServiceWorkerRegistration object whose scope URL matches the provided client URL. The method returns a Promise that resolves to a ServiceWorkerRegistration or undefined.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/getRegistration)
 */
suspend inline fun ServiceWorkerContainer.getRegistration(clientURL: String): ServiceWorkerRegistration? {
    return getRegistrationAsync(
        clientURL = clientURL,
    ).await()
}

/**
 * The **`getRegistration()`** method of the ServiceWorkerContainer interface gets a ServiceWorkerRegistration object whose scope URL matches the provided client URL. The method returns a Promise that resolves to a ServiceWorkerRegistration or undefined.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/getRegistration)
 */
suspend inline fun ServiceWorkerContainer.getRegistration(clientURL: URL): ServiceWorkerRegistration? {
    return getRegistrationAsync(
        clientURL = clientURL,
    ).await()
}

/**
 * The **`getRegistrations()`** method of the ServiceWorkerContainer interface gets all ServiceWorkerRegistrations associated with a ServiceWorkerContainer, in an array. The method returns a Promise that resolves to an array of ServiceWorkerRegistration.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/getRegistrations)
 */
suspend inline fun ServiceWorkerContainer.getRegistrations(): ReadonlyArray<ServiceWorkerRegistration> {
    return getRegistrationsAsync().await()
}

/**
 * The **`register()`** method of the ServiceWorkerContainer interface creates or updates a ServiceWorkerRegistration for the given scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/register)
 */
@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    scriptURL: TrustedScriptURL,
): ServiceWorkerRegistration {
    return registerAsync(
        scriptURL = scriptURL,
    ).await()
}

/**
 * The **`register()`** method of the ServiceWorkerContainer interface creates or updates a ServiceWorkerRegistration for the given scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/register)
 */
@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    scriptURL: TrustedScriptURL,
    options: RegistrationOptions,
): ServiceWorkerRegistration {
    return registerAsync(
        scriptURL = scriptURL,
        options = options,
    ).await()
}

/**
 * The **`register()`** method of the ServiceWorkerContainer interface creates or updates a ServiceWorkerRegistration for the given scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/register)
 */
@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    scriptURL: String,
): ServiceWorkerRegistration {
    return registerAsync(
        scriptURL = scriptURL,
    ).await()
}

/**
 * The **`register()`** method of the ServiceWorkerContainer interface creates or updates a ServiceWorkerRegistration for the given scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/register)
 */
@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    scriptURL: String,
    options: RegistrationOptions,
): ServiceWorkerRegistration {
    return registerAsync(
        scriptURL = scriptURL,
        options = options,
    ).await()
}

/**
 * The **`register()`** method of the ServiceWorkerContainer interface creates or updates a ServiceWorkerRegistration for the given scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/register)
 */
@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    scriptURL: URL,
): ServiceWorkerRegistration {
    return registerAsync(
        scriptURL = scriptURL,
    ).await()
}

/**
 * The **`register()`** method of the ServiceWorkerContainer interface creates or updates a ServiceWorkerRegistration for the given scope.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/ServiceWorkerContainer/register)
 */
@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    scriptURL: URL,
    options: RegistrationOptions,
): ServiceWorkerRegistration {
    return registerAsync(
        scriptURL = scriptURL,
        options = options,
    ).await()
}

@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    module: ServiceWorkerModule,
): ServiceWorkerRegistration {
    return registerAsync(
        module = module,
    ).await()
}

@JsThrows(SecurityError::class)
suspend inline fun ServiceWorkerContainer.register(
    module: ServiceWorkerModule,
    options: RegistrationOptions,
): ServiceWorkerRegistration {
    return registerAsync(
        module = module,
        options = options,
    ).await()
}
