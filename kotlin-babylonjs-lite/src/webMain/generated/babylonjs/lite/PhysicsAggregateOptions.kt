// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createPhysicsAggregate`: mass, material (friction/restitution), and optional shape geometry overrides. */

@JsPlainObject
external interface PhysicsAggregateOptions {
    var mass: Double
    var friction: Double?
    var restitution: Double?
    var radius: Double?
    var pointA: Vec3?
    var pointB: Vec3?
    var extents: Vec3?
    var rotation: Quat?
    var center: Vec3?
    var startAsleep: Boolean?
    var isTriggerShape: Boolean?

    /**
     * Optional pre-built shape. When provided, it is used directly and the
     * primitive-shape build path is skipped. This lets callers supply
     * mesh/convex-hull shapes (built via `createPhysicsShape`) without pulling
     * the mesh-shape code into `createPhysicsAggregate` itself.
     */

    var shape: PhysicsShape?
}
