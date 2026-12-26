// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * XR input sources — controller / hand target-ray + grip poses and
 * select/squeeze events. Pure data + free functions (pillar 4b/4b′). No teleport,
 * hand-joint tracking, or haptics in this pass.
 * /
/ ** Per-frame state for a single XR input source (controller, gaze, transient pointer). */

@JsPlainObject
external interface XrInputSource {
    /** The underlying WebXR input source. */

    val source: XRInputSource_

    /** `"left"`, `"right"`, or `"none"`. */

    val handedness: XrHandedness

    /** How the target ray is produced (`"gaze"`, `"tracked-pointer"`, `"screen"`). */

    val targetRayMode: XrTargetRayMode

    /** World-space target-ray pose (column-major 4×4). Valid only when {@link targetRayTracked}. */

    val targetRayMatrix: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** True when a valid target-ray pose was obtained for the current frame. */

    var targetRayTracked: Boolean

    /** World-space grip pose (column-major 4×4). Valid only when {@link gripTracked}. */

    val gripMatrix: js.typedarrays.Float32Array<js.buffer.ArrayBuffer>

    /** True when a valid grip pose was obtained for the current frame (false if the source has no grip space). */

    var gripTracked: Boolean

    /** True between `selectstart` and `selectend`. */

    var selecting: Boolean

    /** True between `squeezestart` and `squeezeend`. */

    var squeezing: Boolean

    /** Associated gamepad (buttons / axes), if the source exposes one. */

    val gamepad: (web.gamepad.Gamepad)?
}
