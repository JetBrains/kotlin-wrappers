// Automatically generated - do not modify!

package web.payment

import js.promise.PromiseLike
import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * The **`PaymentRequest.abort()`** method of the PaymentRequest interface causes the user agent to end the payment request and to remove any user interface that might be shown.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentRequest/abort)
 */
suspend inline fun PaymentRequest.abort() {
    abortAsync().await()
}

/**
 * The PaymentRequest method **`canMakePayment()`** determines whether or not the request is configured in a way that is compatible with at least one payment method supported by the user agent.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentRequest/canMakePayment)
 */
suspend inline fun PaymentRequest.canMakePayment(): Boolean {
    return canMakePaymentAsync().await().toBoolean()
}

/**
 * The PaymentRequest interface's **`show()`** method instructs the user agent to begin the process of showing and handling the user interface for the payment request to the user.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentRequest/show)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(OperationError::class)
@JsThrows(SecurityError::class)
suspend inline fun PaymentRequest.show(): PaymentResponse {
    return showAsync().await()
}

/**
 * The PaymentRequest interface's **`show()`** method instructs the user agent to begin the process of showing and handling the user interface for the payment request to the user.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentRequest/show)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(OperationError::class)
@JsThrows(SecurityError::class)
suspend inline fun PaymentRequest.show(detailsPromise: PaymentDetailsUpdate): PaymentResponse {
    return showAsync(
        detailsPromise = detailsPromise,
    ).await()
}

/**
 * The PaymentRequest interface's **`show()`** method instructs the user agent to begin the process of showing and handling the user interface for the payment request to the user.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PaymentRequest/show)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(OperationError::class)
@JsThrows(SecurityError::class)
suspend inline fun PaymentRequest.show(detailsPromise: PromiseLike<PaymentDetailsUpdate>): PaymentResponse {
    return showAsync(
        detailsPromise = detailsPromise,
    ).await()
}
