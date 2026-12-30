// Automatically generated - do not modify!

package web.audio

import js.promise.await

/**
 * The **`close()`** method of the AudioContext Interface closes the audio context, releasing any system audio resources that it uses.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioContext/close)
 */
suspend inline fun AudioContext.close() {
    closeAsync().await()
}

/**
 * The **`resume()`** method of the AudioContext interface resumes the progression of time in an audio context that has previously been suspended.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioContext/resume)
 */
suspend inline fun AudioContext.resume() {
    resumeAsync().await()
}

/**
 * The **`suspend()`** method of the AudioContext Interface suspends the progression of time in the audio context, temporarily halting audio hardware access and reducing CPU/battery usage in the process — this is useful if you want an application to power down the audio hardware when it will not be using an audio context for a while.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/AudioContext/suspend)
 */
suspend inline fun AudioContext.suspend() {
    suspendAsync().await()
}
