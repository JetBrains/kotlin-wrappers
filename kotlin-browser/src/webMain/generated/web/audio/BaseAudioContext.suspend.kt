// Automatically generated - do not modify!

package web.audio

import js.buffer.ArrayBuffer
import js.promise.await

/**
 * The **`decodeAudioData()`** method of the BaseAudioContext Interface is used to asynchronously decode audio file data contained in an ArrayBuffer that is loaded from fetch(), XMLHttpRequest, or FileReader. The decoded AudioBuffer is resampled to the AudioContext's sampling rate, then passed to a callback or promise.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/BaseAudioContext/decodeAudioData)
 */
suspend inline fun BaseAudioContext.decodeAudioData(audioData: ArrayBuffer): AudioBuffer {
    return decodeAudioDataAsync(
        audioData = audioData,
    ).await()
}
