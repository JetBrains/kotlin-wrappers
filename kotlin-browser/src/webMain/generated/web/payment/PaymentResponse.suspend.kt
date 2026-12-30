// Automatically generated - do not modify!

package web.payment

import js.promise.await
import web.errors.DOMExceptionType.AbortError
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The PaymentRequest method **`complete()`** of the Payment Request API notifies the user agent that the user interaction is over, and causes any remaining user interface to be closed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentResponse/complete)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
suspend inline fun PaymentResponse.complete() {
    completeAsync().await()
}

/**
 * The PaymentRequest method **`complete()`** of the Payment Request API notifies the user agent that the user interaction is over, and causes any remaining user interface to be closed.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentResponse/complete)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
suspend inline fun PaymentResponse.complete(result: PaymentComplete) {
    completeAsync(
        result = result,
    ).await()
}

/**
 * The PaymentResponse interface's **`retry()`** method makes it possible to ask the user to retry a payment after an error occurs during processing.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentResponse/retry)
 */
suspend inline fun PaymentResponse.retry() {
    retryAsync().await()
}

/**
 * The PaymentResponse interface's **`retry()`** method makes it possible to ask the user to retry a payment after an error occurs during processing.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentResponse/retry)
 */
suspend inline fun PaymentResponse.retry(errorFields: PaymentValidationErrors) {
    retryAsync(
        errorFields = errorFields,
    ).await()
}
