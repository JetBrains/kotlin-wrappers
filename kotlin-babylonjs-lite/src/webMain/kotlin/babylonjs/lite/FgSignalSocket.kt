// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A control-flow (signal) port — plain data. Push model. */

@JsPlainObject
external interface FgSignalSocket {
    val name: String

    /** Wired targets (for outputs): consuming block id + its input signal name. */

    val targets: js.array.ReadonlyArray<FgSignalSocket_19>
}
