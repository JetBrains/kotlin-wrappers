// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create an input manager for an active XR session. Wires `select*`/`squeeze*` and
 * `inputsourceschange` listeners and seeds the current source list.
 */

external fun createXrInputManager(session: web.xr.XRSession, callbacks: XrInputCallbacks): XrInputManager
