// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Query parameters for {@link physicsRaycast}. */

@JsPlainObject
external interface RaycastQuery {
    /** Bitmask describing which collision groups the ray belongs to. Default `~0` (all). */

    var membership: Double?

    /** Bitmask describing which collision groups the ray collides with. Default `~0` (all). */

    var collideWith: Double?

    /** Whether trigger volumes count as hits. Default `false`. */

    var shouldHitTriggers: Boolean?
}
