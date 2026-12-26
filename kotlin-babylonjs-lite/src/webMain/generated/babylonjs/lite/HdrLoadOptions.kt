// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface HdrLoadOptions {
    /** Cubemap face size in pixels. Default 256. */

    var faceSize: Double?

    /** When true, render the HDR cubemap as the skybox background. */

    var useCubemapSkybox: Boolean?

    /** When true, skip the background skybox renderable entirely. */

    var skipSkybox: Boolean?

    /** When true, skip the ground plane. */

    var skipGround: Boolean?

    /** Skybox size matching BJS createDefaultEnvironment skyboxSize option. */

    var skyboxSize: Double?

    /** Explicit skybox origin. When paired with `skyboxSize`, skips automatic scene-bounds sizing. */

    var skyboxPosition: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?
}
