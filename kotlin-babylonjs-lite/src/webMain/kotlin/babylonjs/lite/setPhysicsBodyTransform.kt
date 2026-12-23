// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Teleport a body to a world position + orientation (a pure transform set — velocities are left
 * unchanged). For grab-follow, save-restore, and undo. Also updates the bound node or thin-instance
 * matrices so rendering stays consistent before the next physics step. `position` and `rotation`
 * are world space; with {@link enableHavokParentedPhysics}, a parented node receives the equivalent
 * local pose. An invalid native thin-instance pose or a native rejection that rolls back cleanly
 * warns by default, but throws when parented physics is enabled. A failed rollback or unexpected
 * exception always propagates. Thin-body calls also throw if explicit teleport support was disabled
 * with {@link enableHavokThinInstancePhysics}.
 */

external fun setPhysicsBodyTransform(world: PhysicsWorld, body: PhysicsBody, position: Vec3, rotation: Quat)
