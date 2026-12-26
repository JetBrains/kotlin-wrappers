// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Opaque handle to a Havok constraint between two bodies. */

@JsPlainObject
external interface PhysicsConstraint {
    val bodyA: PhysicsBody
    val bodyB: PhysicsBody
    val type: PhysicsConstraintType
    val options: PhysicsConstraintOptions
    val limits: (js.array.ReadonlyArray<PhysicsConstraintLimit>)?
}
