// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single connection point on a block — input only.
 *  Output connection types are resolved by the emitter at graph-walk time. */

@JsPlainObject
external interface NodeConnection {
    /** Connection name on the owning block (e.g. "rgb", "uv", "color"). */

    val name: String

    /** For inputs only: the upstream block id + output name. Null if unconnected. */

    val source: NodeConnectionRef?
}
