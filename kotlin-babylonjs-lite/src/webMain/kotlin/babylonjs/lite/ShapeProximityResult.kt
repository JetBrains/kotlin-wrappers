// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of a {@link shapeProximity} query. */

@JsPlainObject
external interface ShapeProximityResult {
    /** Whether a body was found within `maxDistance`. */

    var hasHit: Boolean

    /** Distance between the closest points. */

    var distance: Double

    /** Closest point on the query shape (query-shape local space in a zero-offset world). */

    var inputHitPoint: Vec3

    /** Closest point on the hit body (world space). */

    var hitPoint: Vec3

    /** Surface normal at the query-shape closest point. */

    var inputHitNormal: Vec3

    /** Surface normal at the hit-body closest point. */

    var hitNormal: Vec3
}
