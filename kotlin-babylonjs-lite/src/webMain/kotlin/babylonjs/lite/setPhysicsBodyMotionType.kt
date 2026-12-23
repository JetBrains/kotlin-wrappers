// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Switch a body's motion type at runtime (e.g. ANIMATED/kinematic while a prop is grabbed, then
 * DYNAMIC on release). Mutates `body.motionType` so the per-frame step syncs it the right way
 * (ANIMATED: node → body before the step; DYNAMIC: body → node after).
 */

external fun setPhysicsBodyMotionType(world: PhysicsWorld, body: PhysicsBody, motionType: PhysicsMotionType)
