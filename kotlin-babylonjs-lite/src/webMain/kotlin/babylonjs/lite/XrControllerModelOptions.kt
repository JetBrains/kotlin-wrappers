// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link controllerModels} / {@link createXrControllerModels}. */

@JsPlainObject
external interface XrControllerModelOptions {
    /** Custom per-controller mesh builder. Defaults to a generic handle box tinted by
     *  handedness. Also used as the placeholder while a {@link profiles} model loads. */

    var meshFactory: XrControllerMeshFactory?

    /** Load real per-hand GLB motion-controller models from the WebXR Input Profiles
     *  registry (Babylon.js `CONTROLLER_MODEL_LOADING`) and animate buttons / trigger /
     *  thumbstick from live gamepad state. `true` uses the default jsDelivr CDN; pass an
     *  object to override the base URL. The handle box shows as a placeholder until a
     *  source's model resolves. Adds a network dependency + the glTF loader to the bundle
     *  (dynamic-imported on demand), so it stays fully opt-in. */

    var profiles: (JsAny /* boolean | XrMotionControllerProfileOptions */)?
}
