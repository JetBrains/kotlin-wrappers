// Automatically generated - do not modify!

package web.xr

import js.promise.await
import web.errors.DOMExceptionType.*
import web.errors.JsThrows

/**
 * Attempts to initialize an XRSession for the given mode if possible, entering immersive
 * mode if necessary.
 * @param mode
 * @param options
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(SecurityError::class)
suspend inline fun XRSystem.requestSession(
    mode: XRSessionMode,
): XRSession {
    return requestSessionAsync(
        mode = mode,
    ).await()
}

/**
 * Attempts to initialize an XRSession for the given mode if possible, entering immersive
 * mode if necessary.
 * @param mode
 * @param options
 */
@JsThrows(InvalidStateError::class)
@JsThrows(NotSupportedError::class)
@JsThrows(SecurityError::class)
suspend inline fun XRSystem.requestSession(
    mode: XRSessionMode,
    options: XRSessionInit,
): XRSession {
    return requestSessionAsync(
        mode = mode,
        options = options,
    ).await()
}

/**
 * Queries if a given mode may be supported by the user agent and device capabilities.
 * @param mode
 */
@JsThrows(SecurityError::class)
suspend inline fun XRSystem.isSessionSupported(mode: XRSessionMode): Boolean {
    return isSessionSupportedAsync(
        mode = mode,
    ).await().toBoolean()
}
