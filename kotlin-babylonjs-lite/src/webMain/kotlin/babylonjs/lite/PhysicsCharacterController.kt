// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * A physics-driven character controller. Create one with
 * {@link createPhysicsCharacterController}; drive it each physics step with
 * {@link PhysicsCharacterController.moveWithCollisions} and read back the resolved position
 * with {@link PhysicsCharacterController.getPosition}.
 */

open external class PhysicsCharacterController {
    /** Minimum separation kept from surfaces, in metres. Default `0.05`. */

    var keepDistance: Double

    /** Extra distance over which a contact is still tracked. Default `0.1`. */

    var keepContactTolerance: Double

    /** Maximum number of cast iterations per integration step. Default `10`. */

    var maxCastIterations: Double

    /** Speed at which penetrations are pushed out. Default `1.0`. */

    var penetrationRecoverySpeed: Double

    /** Static-friction coefficient against surfaces. Default `0`. */

    var staticFriction: Double

    /** Dynamic-friction coefficient against surfaces. Default `1`. */

    var dynamicFriction: Double

    /** Cosine of the steepest slope the character can stand on. Default `0.5` (60°). */

    var maxSlopeCosine: Double

    /** Upper bound on per-solve character speed. Default `10`. */

    var maxCharacterSpeedForSolver: Double

    /** World up vector. Default `(0, 1, 0)`. */

    var up: Vec3

    /** Push strength applied to dynamic bodies the character contacts. Default `1e38`. */

    var characterStrength: Double

    /** Acceleration factor used by {@link calculateMovement}. Default `0.05`. */

    var acceleration: Double

    /** Maximum world-space acceleration used by {@link calculateMovement}. Default `50`. */

    var maxAcceleration: Double

    /** Character mass used when reacting to gravity against dynamic bodies. Default `0`. */

    var characterMass: Double

    /**
     * Fires once per dynamic body the character pushes during a step, just before the reactive
     * impulse is applied. Mirrors Babylon.js' `onTriggerCollisionObservable`. Subscribe with
     * `.add(cb)`; the returned disposer removes the subscription.
     */

    val onTriggerCollisionObservable: CharacterCollisionObservable

    constructor(world: PhysicsWorld, position: Vec3, options: PhysicsCharacterControllerOptions)

    /** Release the controller's body, shape, and query collectors. */

    fun dispose()

    /** Get the current character position (world space). The returned vector is owned by the controller. */

    fun getPosition(): Vec3

    /** Get the Havok body backing this character controller. */

    fun getBody(): PhysicsBody

    /** Teleport the character to a new position, clearing any swept motion. */

    fun setPosition(position: Vec3)

    /**
     * The shape options used to build the collision capsule. Reflects the values passed at
     * construction or the last call to {@link setShapeOptions}.
     */

    var shapeOptions: PhysicsCharacterControllerOptions

    /**
     * Set new shape options and rebuild the collision capsule accordingly.
     *
     * This is the supported way to change the capsule for common character features such as
     * crouching, standing, crawling or sliding without recreating the controller (which would lose
     * its position, velocity, support state and event subscriptions). The old Havok shape is
     * released and replaced with a new one built from `options.capsuleHeight` / `options.capsuleRadius`.
     *
     * @param options - New capsule dimensions.
     * @param preserveFootPosition - When `true` (default), the controller position is adapted so the
     * world-space foot position (center - up * height/2) is kept fixed as the height changes; when
     * `false`, the position is left unchanged.
     */

    fun setShapeOptions(options: PhysicsCharacterControllerOptions, preserveFootPosition: Boolean? = definedExternally)

    /** Get the current character velocity (world space). The returned vector is owned by the controller. */

    fun getVelocity(): Vec3

    /** Set the character velocity (world space). */

    fun setVelocity(velocity: Vec3)

    /**
     * Move the character by a displacement this physics step, sliding along any geometry it meets.
     * @param displacement - Requested world-space displacement for this step.
     */

    fun moveWithCollisions(displacement: Vec3)

    /**
     * Advance the controller using a velocity already chosen for this step (instead of a raw
     * displacement). Mirrors Babylon.js' `integrate`: it picks a cast direction from the current
     * velocity and surface info, then runs the collide-and-slide.
     * @param deltaTime - Step duration in seconds.
     * @param surfaceInfo - Surface info from a prior {@link checkSupport} call.
     * @param gravity - Gravity applied to the character this step.
     */

    fun integrate(deltaTime: Double, surfaceInfo: CharacterSurfaceInfo, gravity: Vec3)

    /**
     * Probe the surface under the character along a direction (usually gravity) to classify support.
     * @param deltaTime - Step duration in seconds.
     * @param direction - Direction to probe, usually the gravity direction.
     * @returns Support classification and averaged surface motion/normal.
     */

    fun checkSupport(deltaTime: Double, direction: Vec3): CharacterSurfaceInfo

    /**
     * Compute a target velocity from the current state, a desired velocity, and surface info — a
     * helper for steering input into surface-aware motion.
     * @param deltaTime - Step duration in seconds.
     * @param forwardWorld - Character forward direction (world space).
     * @param surfaceNormal - Supporting surface normal.
     * @param currentVelocity - Current character velocity.
     * @param surfaceVelocity - Velocity induced by the surface.
     * @param desiredVelocity - Desired character velocity.
     * @param upWorld - Up vector (world space).
     * @returns The new velocity vector.
     */

    fun calculateMovement(
        deltaTime: Double,
        forwardWorld: Vec3,
        surfaceNormal: Vec3,
        currentVelocity: Vec3,
        surfaceVelocity: Vec3,
        desiredVelocity: Vec3,
        upWorld: Vec3,
    ): Vec3
}
