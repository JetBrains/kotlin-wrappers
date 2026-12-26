// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Configuration for `createCircleOfConfusionPostProcessTask`.
 *
 * Models Babylon.js's `FrameGraphCircleOfConfusionTask` +
 * `ThinCircleOfConfusionPostProcess`.
 */

@JsPlainObject
external interface CircleOfConfusionPostProcessTaskConfig : PostProcessTaskConfigOmit_8 {
    /** Depth texture supplying per-pixel scene depth. With `depthNotNormalized`
     *  it must store **camera-space (view) depth** (the geometry renderer's
     *  VIEW_DEPTH attachment); otherwise it stores normalized [0,1] view depth. */

    var depthTexture: RenderTarget

    /** Camera used to read minZ/maxZ when the depth is normalized. */

    var camera: Camera

    /** Max lens size in scene units / 1000 (e.g. mm). Standard cameras are 50mm. Default 50. */

    var lensSize: Double?

    /** F-Stop of the camera. Aperture diameter = lensSize / fStop. Default 1.4. */

    var fStop: Double?

    /** Distance from the camera to focus on, in scene units / 1000. Default 2000. */

    var focusDistance: Double?

    /** Focal length of the camera in scene units / 1000. Default 50. */

    var focalLength: Double?

    /** When true the depth texture stores camera-space depth (0..maxZ, or
     *  0..-maxZ in a right-handed build, like the geometry renderer's VIEW_DEPTH)
     *  rather than normalized [0,1] depth, skipping the `cameraMinMaxZ` reconstruction. */

    var depthNotNormalized: Boolean?
}
