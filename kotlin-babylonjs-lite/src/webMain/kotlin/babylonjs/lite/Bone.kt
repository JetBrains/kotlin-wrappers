// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single bone of a {@link Skeleton}. Pure data — drive it via the `setBone*`
 *  functions, addressing it through its owning `Skeleton`. */

@JsPlainObject
external interface Bone {
    /** Bone (joint node) name from the glTF, or `bone_<index>` when unnamed. */

    val name: String

    /** Nearest ancestor joint in the same skin, or null for a root joint. */

    val parent: Bone?
}
