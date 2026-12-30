// Automatically generated - do not modify!

package web.speech

import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * The **`available()`** static method of the Web Speech API checks whether the specified languages are available for speech recognition at the given quality level.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SpeechRecognition/available_static)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(SyntaxError::class)
suspend inline fun SpeechRecognition.Companion.available(options: SpeechRecognitionOptions): SpeechRecognitionAvailabilityStatus {
    return availableAsync(
        options = options,
    ).await()
}

/**
 * The **`install()`** static method of the Web Speech API installs the required language packs for on-device speech recognition in the specified languages and quality level.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/SpeechRecognition/install_static)
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(SyntaxError::class)
suspend inline fun SpeechRecognition.Companion.install(options: SpeechRecognitionOptions): Boolean {
    return installAsync(
        options = options,
    ).await().toBoolean()
}
