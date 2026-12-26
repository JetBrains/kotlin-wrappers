// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link pickWithRay}. */

@JsPlainObject
external interface RayPickOptions {
    /** Return `true` for a mesh that may be picked. By default, `pickable === false`
     *  meshes are skipped before this runs; visibility does not affect native Lite picking. */

    var predicate: ((mesh: Mesh) -> Boolean)?

    /** Skip Lite's default `pickable === false` exclusion. Intended for adapters
     *  whose predicate fully defines eligibility. */

    var skipPickableCheck: Boolean?
}
