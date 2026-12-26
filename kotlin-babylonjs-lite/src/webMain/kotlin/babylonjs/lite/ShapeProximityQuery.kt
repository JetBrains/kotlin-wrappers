// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Query parameters for {@link shapeProximity}. */

@JsPlainObject
external interface ShapeProximityQuery {
    /** Shape to test for proximity. */

    var shape: PhysicsShape

    /** World-space position of the query shape. */

    var position: Vec3

    /** World-space orientation of the query shape. */

    var rotation: Quat

    /** Maximum distance to search for a nearby body. */

    var maxDistance: Double

    /** Whether trigger volumes count as hits. Default `false`. */

    var shouldHitTriggers: Boolean?
}
