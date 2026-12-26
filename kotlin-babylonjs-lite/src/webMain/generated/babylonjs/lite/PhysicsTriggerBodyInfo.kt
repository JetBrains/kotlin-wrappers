// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Trigger event including the two participating bodies. */

@JsPlainObject
external interface PhysicsTriggerBodyInfo : PhysicsTriggerInfo {
    /** First body reported by Havok, or `null` if it is no longer tracked. */

    var bodyA: PhysicsBody?

    /** Thin-instance index of `bodyA`, or `-1` when the body is no longer tracked. */

    var bodyAIndex: Double

    /** Second body reported by Havok, or `null` if it is no longer tracked. */

    var bodyB: PhysicsBody?

    /** Thin-instance index of `bodyB`, or `-1` when the body is no longer tracked. */

    var bodyBIndex: Double
}
