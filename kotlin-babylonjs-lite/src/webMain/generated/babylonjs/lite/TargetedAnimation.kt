// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Lightweight public description of one target affected by an animation group. */

@JsPlainObject
external interface TargetedAnimation {
    /** Runtime target object when one is directly addressable. */

    val target: (JsAny /* object */)?

    /** glTF node or bone name when available. */

    val targetName: String?

    /** glTF node index for node channels. Undefined for manual property tracks. */

    val nodeIndex: Double?

    /** Animated path, e.g. `translation`, `rotation`, `scale`, `weights`, or a manual property path. */

    val path: String
}
