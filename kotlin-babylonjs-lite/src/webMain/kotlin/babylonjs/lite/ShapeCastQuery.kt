// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Query parameters for {@link shapeCast}. */

external interface ShapeCastQuery {
    /** Shape to sweep through the world. */

    var shape: PhysicsShape

    /** World-space orientation held constant during the sweep. */

    var rotation: Quat

    /** World-space sweep start position. */

    var startPosition: Vec3

    /** World-space sweep end position. */

    var endPosition: Vec3

    /** Whether trigger volumes count as hits. Default `false`. */

    var shouldHitTriggers: Boolean?

    /** Body to exclude, such as the body whose own shape is being swept. */

    var ignoreBody: PhysicsBody?
}
