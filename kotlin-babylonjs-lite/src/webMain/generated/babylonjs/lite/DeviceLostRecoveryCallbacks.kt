// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Callback surface shared by public rendering-context device-recovery enablers. */

@JsPlainObject
external interface DeviceLostRecoveryCallbacks {
    /** Called immediately after loss is detected and before a replacement device is requested. */

    var onLost: ((info: web.gpu.GPUDeviceLostInfo) -> Unit)?

    /** Called after the replacement device, surfaces, and enabled rendering contexts are ready. */

    var onRecovered: (() -> Unit)?

    /** Called when replacement-device acquisition or rendering-context rebuilding fails. */

    var onRecoveryFailed: ((error: JsAny?) -> Unit)?
}
