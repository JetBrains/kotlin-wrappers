// Automatically generated - do not modify!

package web.navigator

import js.array.ReadonlyArray
import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows
import web.mediaencrypted.MediaKeySystemAccess
import web.mediaencrypted.MediaKeySystemConfiguration
import web.midi.MIDIAccess
import web.midi.MIDIOptions
import web.share.ShareData

/**
 * The **`requestMIDIAccess()`** method of the Navigator interface returns a Promise representing a request for access to MIDI devices on a user's system. This method is part of the Web MIDI API, which provides a means for accessing, enumerating, and manipulating MIDI devices.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/requestMIDIAccess)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotSupportedError::class)
suspend inline fun Navigator.requestMIDIAccess(): MIDIAccess {
    return requestMIDIAccessAsync().await()
}

/**
 * The **`requestMIDIAccess()`** method of the Navigator interface returns a Promise representing a request for access to MIDI devices on a user's system. This method is part of the Web MIDI API, which provides a means for accessing, enumerating, and manipulating MIDI devices.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/requestMIDIAccess)
 */
@JsThrows(AbortError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
@JsThrows(NotSupportedError::class)
suspend inline fun Navigator.requestMIDIAccess(options: MIDIOptions): MIDIAccess {
    return requestMIDIAccessAsync(
        options = options,
    ).await()
}

/**
 * The **`requestMediaKeySystemAccess()`** method of the Navigator interface returns a Promise which delivers a MediaKeySystemAccess object that can be used to access a particular media key system, which can in turn be used to create keys for decrypting a media stream.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/requestMediaKeySystemAccess)
 */
@JsThrows(NotSupportedError::class)
@JsThrows(SecurityError::class)
suspend inline fun Navigator.requestMediaKeySystemAccess(
    keySystem: String,
    supportedConfigurations: ReadonlyArray<MediaKeySystemConfiguration>,
): MediaKeySystemAccess {
    return requestMediaKeySystemAccessAsync(
        keySystem = keySystem,
        supportedConfigurations = supportedConfigurations,
    ).await()
}

/**
 * The **`share()`** method of the Navigator interface invokes the native sharing mechanism of the device to share data such as text, URLs, or files. The available share targets depend on the device, but might include the clipboard, contacts and email applications, websites, Bluetooth, etc.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/share)
 */
@JsThrows(AbortError::class)
@JsThrows(DataError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
suspend inline fun Navigator.share() {
    shareAsync().await()
}

/**
 * The **`share()`** method of the Navigator interface invokes the native sharing mechanism of the device to share data such as text, URLs, or files. The available share targets depend on the device, but might include the clipboard, contacts and email applications, websites, Bluetooth, etc.
 * Available only in secure contexts.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/Navigator/share)
 */
@JsThrows(AbortError::class)
@JsThrows(DataError::class)
@JsThrows(InvalidStateError::class)
@JsThrows(NotAllowedError::class)
suspend inline fun Navigator.share(data: ShareData) {
    shareAsync(
        data = data,
    ).await()
}
