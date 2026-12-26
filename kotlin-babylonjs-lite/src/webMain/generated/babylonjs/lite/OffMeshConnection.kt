// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Off-mesh connection (teleport segment) baked into the navmesh. */

@JsPlainObject
external interface OffMeshConnection {
    var startPosition: Vec3
    var endPosition: Vec3
    var radius: Double
    var bidirectional: Boolean

    /** @defaultValue 0 */

    var area: Double?

    /** @defaultValue 1 */

    var flags: Double?
    var userId: Double?
}
