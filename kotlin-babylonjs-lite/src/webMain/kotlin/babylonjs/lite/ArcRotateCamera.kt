// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** ArcRotateCamera — orbits around a target point.
 *  Uses Babylon.js convention: left-handed, alpha=rotation around Y, beta=elevation.
 *  Plain data + methods. Does NOT know about the scene.
 *
 *  Push-based dirty tracking: alpha/beta/radius use Object.defineProperty,
 *  target uses ObservableVec3. Changes call wm.markLocalDirty() immediately.
 *
 *  Inertia follows the Babylon.js model: input handlers accumulate per-frame
 *  offsets (inertialAlphaOffset, etc.) which are applied and exponentially
 *  decayed each frame by the controls module. */

@JsPlainObject
external interface ArcRotateCamera : Camera, IWorldMatrixProvider, IParentable {
    var alpha: Double
    var beta: Double
    var radius: Double
    var target: Vec3

    /** Inertia coefficient for rotation and zoom (0 = instant stop, 0.9 = default, 1 = no decay). */

    var inertia: Double

    /** Inertia coefficient for panning (0 = instant stop, 0.9 = default). */

    var panningInertia: Double

    /** Mouse-drag orbit sensitivity (HIGHER = slower rotation). Babylon default 1000. */

    var angularSensibility: Double

    /** Right-drag panning sensitivity in pixels-per-unit (LOWER = faster pan). Babylon default 50. */

    var panningSensibility: Double

    /** Wheel-zoom sensitivity (HIGHER = slower zoom). Babylon default 3. */

    var wheelPrecision: Double

    /** Per-frame inertial offsets — accumulated by input, applied & decayed each frame. */

    var inertialAlphaOffset: Double
    var inertialBetaOffset: Double
    var inertialRadiusOffset: Double
    var inertialPanningX: Double
    var inertialPanningY: Double

    /**
     * Optional orbit limits enforced by {@link attachControl}'s per-frame loop.
     * `undefined` means unbounded on that side. Set these via {@link setCameraLimits}
     * so the current pose is clamped immediately (and inertia zeroed at the wall),
     * avoiding any overshoot-then-snap jiggle. Angles are in radians.
     */

    var lowerAlphaLimit: Double?
    var upperAlphaLimit: Double?
    var lowerBetaLimit: Double?
    var upperBetaLimit: Double?
    var lowerRadiusLimit: Double?
    var upperRadiusLimit: Double?
}
