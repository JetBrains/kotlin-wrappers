// Automatically generated - do not modify!

package web.serial

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.DOMExceptionType.NetworkError
import web.errors.JsThrows

/**
 * The **`close()`** method of the SerialPort interface returns a Promise that resolves when the port closes.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SerialPort/close)
 */
suspend inline fun SerialPort.close() {
    closeAsync().await()
}

/**
 * The **`forget()`** method of the SerialPort interface returns a Promise that resolves when access to the serial port is revoked.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SerialPort/forget)
 */
suspend inline fun SerialPort.forget() {
    forgetAsync().await()
}

/**
 * The **`getSignals()`** method of the SerialPort interface returns a Promise that resolves with an object containing the current state of the port's control signals.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SerialPort/getSignals)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NetworkError::class)
suspend inline fun SerialPort.getSignals(): SerialInputSignals {
    return getSignalsAsync().await()
}

/**
 * The **`open()`** method of the SerialPort interface returns a Promise that resolves when the port is opened. By default the port is opened with 8 data bits, 1 stop bit and no parity checking. The baudRate parameter is required.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SerialPort/open)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NetworkError::class)
suspend inline fun SerialPort.open(options: SerialOptions) {
    openAsync(
        options = options,
    ).await()
}

/**
 * The **`setSignals()`** method of the SerialPort interface sets control signals on the port and returns a Promise that resolves when they are set.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SerialPort/setSignals)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NetworkError::class)
suspend inline fun SerialPort.setSignals() {
    setSignalsAsync().await()
}

/**
 * The **`setSignals()`** method of the SerialPort interface sets control signals on the port and returns a Promise that resolves when they are set.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SerialPort/setSignals)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NetworkError::class)
suspend inline fun SerialPort.setSignals(signals: SerialOutputSignals) {
    setSignalsAsync(
        signals = signals,
    ).await()
}
