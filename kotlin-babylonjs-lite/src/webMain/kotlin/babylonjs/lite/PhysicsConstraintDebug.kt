// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Minimal constraint debug data consumed by the Lite PhysicsViewer. */

@JsPlainObject
external interface PhysicsConstraintDebug {
    val bodyA: PhysicsBody
    val bodyB: PhysicsBody
    val pivotA: Vec3
    val pivotB: Vec3
    val axisA: Vec3?
    val axisB: Vec3?
    val perpAxisA: Vec3?
    val perpAxisB: Vec3?
    val type: Double?
}
