// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createFlatGroundData` and {@link createGroundFromHeightMap}. */

@JsPlainObject
external interface GroundOptions {
    var width: Double?
    var height: Double?
    var subdivisions: Double?
    var minHeight: Double?
    var maxHeight: Double?

    /** UV scale factor [uScale, vScale]. Multiplies generated UVs for texture tiling. Default [1, 1]. */

    var uvScale: (js.array.Tuple2<JsNumber, JsNumber>)?
}
