// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Configuration for `createDepthOfFieldPostProcessTask`.
 *
 * Models Babylon.js's `FrameGraphDepthOfFieldTask` + `ThinDepthOfFieldEffect`:
 * a circle-of-confusion pass feeds a stack of CoC-weighted separable blurs,
 * which are merged back over the sharp image for a physically-plausible
 * depth-of-field effect.
 */

@JsPlainObject
external interface DepthOfFieldPostProcessTaskConfig : PostProcessTaskSettings {
    /** Depth texture. With `depthNotNormalized` it stores camera-space (view)
     *  depth; otherwise normalized [0,1] view depth. */

    var depthTexture: RenderTarget

    /** Camera used to read minZ/maxZ when the depth is normalized. */

    var camera: Camera

    /** Max lens size in scene units / 1000. Default 50. */

    var lensSize: Double?

    /** F-Stop of the camera. Default 1.4. */

    var fStop: Double?

    /** Distance from the camera to focus on, in scene units / 1000. Default 2000. */

    var focusDistance: Double?

    /** Focal length of the camera in scene units / 1000. Default 50. */

    var focalLength: Double?

    /** Blur quality. Default {@link DepthOfFieldBlurLevel.Low}. */

    var blurLevel: DepthOfFieldBlurLevel?

    /** When true the depth texture stores camera-space depth (0..maxZ, or 0..-maxZ in a right-handed build). */

    var depthNotNormalized: Boolean?
}
