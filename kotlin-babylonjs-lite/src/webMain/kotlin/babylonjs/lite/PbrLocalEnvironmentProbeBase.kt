// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface PbrLocalEnvironmentProbeBase {
    /** Prefiltered cubemap copied into the shared cube texture array. */

    val environment: EnvironmentTextures

    /** Cubemap capture position in world space. */

    val capturePosition: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Centre of the parallax-projection volume in world space. */

    val projectionPosition: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Centre of the influence volume in world space. */

    val influencePosition: js.array.Tuple3<JsNumber, JsNumber, JsNumber>

    /** Probe yaw in radians. Defaults to zero. */

    val angleRadians: Double?

    /** Linear RGB used by the optional per-fragment blend-color diagnostic. */

    val debugColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
}
