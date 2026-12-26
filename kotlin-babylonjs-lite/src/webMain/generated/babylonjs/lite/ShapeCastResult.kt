// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of a {@link shapeCast} query. */

@JsPlainObject
external interface ShapeCastResult {
    /** Whether the swept shape hit a body. */

    var hasHit: Boolean

    /** Fraction along the sweep (`startPosition`→`endPosition`) where contact first occurs. */

    var fraction: Double

    /** Contact point on the swept shape (query-shape space). */

    var inputHitPoint: Vec3

    /** Contact point on the hit body (world space). */

    var hitPoint: Vec3

    /** Surface normal at the swept-shape contact. */

    var inputHitNormal: Vec3

    /** Surface normal at the hit-body contact. */

    var hitNormal: Vec3
}
