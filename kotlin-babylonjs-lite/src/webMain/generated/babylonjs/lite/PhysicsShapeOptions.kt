// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createPhysicsShape`: the shape type plus its geometry parameters. */

@JsPlainObject
external interface PhysicsShapeOptions {
    var type: PhysicsShapeType
    var parameters: PhysicsShapeParameters?

    /** Mesh or transform hierarchy used when `type` is `MESH` or `CONVEX_HULL`. */

    var mesh: SceneNode?

    /** When true, mesh and convex-hull shapes accumulate descendant meshes under `mesh`. */

    var includeChildMeshes: Boolean?
}
