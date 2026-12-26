// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A data input/output port — plain data. */

@JsPlainObject
external interface FgDataSocket {
    val name: String
    val type: FgType

    /** Wired source (for inputs): producing block id + its output socket name. */

    var source: FgDataSocket_15?

    /** Literal fallback used when `source` is undefined. */

    var defaultValue: FgValue?
}
