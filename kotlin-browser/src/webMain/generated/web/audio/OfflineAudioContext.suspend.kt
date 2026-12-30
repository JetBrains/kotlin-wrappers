// Automatically generated - do not modify!

package web.audio

import js.promise.await
import web.errors.DOMExceptionType.InvalidStateError
import web.errors.JsThrows

/**
 * The **`resume()`** method of the OfflineAudioContext interface resumes the progression of time in an audio context that has been suspended. The promise resolves immediately because the OfflineAudioContext does not require the audio hardware.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/OfflineAudioContext/resume)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun OfflineAudioContext.resume() {
    resumeAsync().await()
}

/**
 * The **`startRendering()`** method of the OfflineAudioContext Interface starts rendering the audio graph, taking into account the current connections and the current scheduled changes.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/OfflineAudioContext/startRendering)
 */
suspend inline fun OfflineAudioContext.startRendering(): AudioBuffer {
    return startRenderingAsync().await()
}

/**
 * The **`suspend()`** method of the OfflineAudioContext interface schedules a suspension of the time progression in the audio context at the specified time and returns a promise. This is generally useful at the time of manipulating the audio graph synchronously on OfflineAudioContext.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/OfflineAudioContext/suspend)
 */
@JsThrows(InvalidStateError::class)
suspend inline fun OfflineAudioContext.suspend(suspendTime: Double) {
    suspendAsync(
        suspendTime = suspendTime,
    ).await()
}
