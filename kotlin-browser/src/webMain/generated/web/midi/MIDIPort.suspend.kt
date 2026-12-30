// Automatically generated - do not modify!

package web.midi

import js.promise.await
import web.errors.DOMExceptionType.NotAllowedError
import web.errors.JsThrows

/**
 * The **`close()`** method of the MIDIPort interface makes the access to the MIDI device connected to this MIDIPort unavailable.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MIDIPort/close)
 */
suspend inline fun MIDIPort.close(): MIDIPort {
    return closeAsync().await()
}

/**
 * The **`open()`** method of the MIDIPort interface makes the MIDI device connected to this MIDIPort explicitly available.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MIDIPort/open)
 */
@JsThrows(NotAllowedError::class)
suspend inline fun MIDIPort.open(): MIDIPort {
    return openAsync().await()
}
