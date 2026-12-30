// Automatically generated - do not modify!

package web.mediastreams

import js.promise.await

/**
 * The **`applyConstraints()`** method of the MediaStreamTrack interface applies a set of constraints to the track; these constraints let the website or app establish ideal values and acceptable ranges of values for the constrainable properties of the track, such as frame rate, dimensions, echo cancellation, and so forth.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaStreamTrack/applyConstraints)
 */
suspend inline fun MediaStreamTrack.applyConstraints() {
    applyConstraintsAsync().await()
}

/**
 * The **`applyConstraints()`** method of the MediaStreamTrack interface applies a set of constraints to the track; these constraints let the website or app establish ideal values and acceptable ranges of values for the constrainable properties of the track, such as frame rate, dimensions, echo cancellation, and so forth.
 *
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/MediaStreamTrack/applyConstraints)
 */
suspend inline fun MediaStreamTrack.applyConstraints(constraints: MediaTrackConstraints) {
    applyConstraintsAsync(
        constraints = constraints,
    ).await()
}
