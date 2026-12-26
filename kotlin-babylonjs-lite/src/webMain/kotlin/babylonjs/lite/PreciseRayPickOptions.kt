// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for the opt-in triangle-precise synchronous picker. */

@JsPlainObject
external interface PreciseRayPickOptions {
    /** Return `true` for a mesh instance that may be picked. `thinInstanceIndex` is
     *  `-1` for an ordinary mesh. */

    var predicate: ((mesh: Mesh, thinInstanceIndex: Double) -> Boolean)?

    /** Skip Lite's default `pickable === false` exclusion. */

    var skipPickableCheck: Boolean?

    /** Return the first triangle hit instead of searching for the nearest hit. */

    var fastCheck: Boolean?

    /** Return `true` for a triangle that may be picked. Coordinates and ray are mesh-local. */

    var trianglePredicate: TrianglePickingPredicate?
}
