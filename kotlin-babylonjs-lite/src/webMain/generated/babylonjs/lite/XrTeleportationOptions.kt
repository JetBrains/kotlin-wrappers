// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link teleportation} / {@link createXrTeleportation}. */

@JsPlainObject
external interface XrTeleportationOptions {
    /** Meshes that count as teleportable floor. A ray only teleports when it lands on
     *  one of these. Mutually exclusive with {@link floorPredicate}. */

    var floorMeshes: (js.array.ReadonlyArray<Mesh>)?

    /** Predicate selecting teleportable floor meshes (alternative to {@link floorMeshes}).
     *  When neither is given, any surface whose world normal points roughly up is floor. */

    var floorPredicate: ((mesh: Mesh) -> Boolean)?

    /** Meshes that BLOCK the teleport ray (e.g. walls): aiming so the arc lands on one shows
     *  the arc in {@link blockedColor} and refuses to teleport, even if the surface would
     *  otherwise read as floor. Explicit blockers win over the floor test. Combine with
     *  {@link blockerPredicate} / {@link blockAllPickableMeshes}. */

    var pickBlockerMeshes: (js.array.ReadonlyArray<Mesh>)?

    /** Predicate selecting blocker meshes (in addition to {@link pickBlockerMeshes}). */

    var blockerPredicate: ((mesh: Mesh) -> Boolean)?

    /** Treat every pickable mesh that isn't floor as a blocker, so you can't teleport through
     *  or past solid geometry. Default `false`. */

    var blockAllPickableMeshes: Boolean?

    /** Arc tint while the aim is blocked. Default red `[1, 0.25, 0.25]` (Babylon blocked-ray red). */

    var blockedColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Reticle + arc tint while aiming at valid floor. Default Babylon teleport blue. */

    var color: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Max horizontal reach of the aim arc in metres. Default `20`. */

    var maxLength: Double?

    /** Parabolic aim arc (curves down under gravity so you can aim up/down onto floors at
     *  other heights). Set `false` for a straight ray. Default `true`. */

    var parabolic: Boolean?

    /** Launch speed (m/s) of the parabolic arc — higher flattens it, lower curves it more.
     *  Only affects arc shape, not reach. Default `7`. */

    var parabolaSpeed: Double?

    /** Downward acceleration (m/s²) applied to the parabolic arc. Default `9.8`. */

    var gravity: Double?

    /** Let the stick's left/right lean set the heading you face after teleporting, previewed
     *  by a floor arrow. Default `true`. */

    var rotateToDirection: Boolean?

    /** Enable thumbstick left/right snap-turn (when not aiming). Default `true`. */

    var snapTurn: Boolean?

    /** Snap-turn step in radians. Default `Math.PI / 4` (45°). */

    var rotationAngle: Double?

    /** Thumbstick magnitude past which forward = aim and sideways = turn. Default `0.7`. */

    var thumbstickThreshold: Double?
}
