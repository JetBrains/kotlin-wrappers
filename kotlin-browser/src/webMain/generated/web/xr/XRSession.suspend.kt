// Automatically generated - do not modify!

package web.xr

import js.promise.await

/**
 * Ends the WebXR session. Returns a promise which resolves when the
 * session has been shut down.
 */
suspend inline fun XRSession.end() {
    endAsync().await()
}

/**
 * Requests that a new XRReferenceSpace of the specified type be created.
 * Returns a promise which resolves with the XRReferenceSpace or
 * XRBoundedReferenceSpace which was requested, or throws a NotSupportedError if
 * the requested space type isn't supported by the device.
 */
suspend inline fun XRSession.requestReferenceSpace(type: XRReferenceSpaceType): XRSpace /* XRReferenceSpace | XRBoundedReferenceSpace */ {
    return requestReferenceSpaceAsync(
        type = type,
    ).await()
}

suspend inline fun XRSession.updateRenderState() {
    updateRenderStateAsync().await()
}

suspend inline fun XRSession.updateRenderState(renderStateInit: XRRenderStateInit) {
    updateRenderStateAsync(
        renderStateInit = renderStateInit,
    ).await()
}

suspend inline fun XRSession.updateTargetFrameRate(rate: Float) {
    updateTargetFrameRateAsync(
        rate = rate,
    ).await()
}
