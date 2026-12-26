// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface PbrLocalEnvironmentProbeGridCell {
    val coordinates: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    val probeIndices: js.array.ReadonlyArray<JsNumber>

    /** True when the queried point was clamped to a boundary voxel. */

    val outside: Boolean
}
