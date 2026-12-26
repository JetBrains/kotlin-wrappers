// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options controlling where motion-controller profiles + models are fetched from. */

@JsPlainObject
external interface XrMotionControllerProfileOptions {
    /** Base URL of the WebXR Input Profiles asset registry (must end in `/`).
     *  Defaults to {@link DEFAULT_PROFILES_BASE_URL}. Point this at a self-hosted
     *  mirror to avoid the CDN dependency. */

    var baseUrl: String?
}
