// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enable or disable collision-event reporting for a single body by setting its Havok event mask.
 *
 * Only bodies with events enabled contribute to the stream read by {@link onPhysicsCollision};
 * a collision is reported when at least one of the two touching bodies has events enabled.
 * @param world - The physics world owning the body.
 * @param body - The body to toggle collision events on.
 * @param enabled - `true` to report STARTED/CONTINUED/FINISHED events, `false` to silence the body.
 */

external fun setPhysicsBodyCollisionEventsEnabled(world: PhysicsWorld, body: PhysicsBody, enabled: Boolean)
