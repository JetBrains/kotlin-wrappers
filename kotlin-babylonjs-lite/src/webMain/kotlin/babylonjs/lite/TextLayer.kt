// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pure-data 2D text layer. Mutate fields directly between frames. */

@JsPlainObject
external interface TextLayer {
    val `data`: TextData
    var positionPx: TextLayer_60
    var rotationRad: Double
    var scale: Double
    var order: Double
    var opacity: Double

    /** Coverage gamma for anti-aliased edges (see `TextLayerOptions.coverageGamma`). Default 1. */

    var coverageGamma: Double
    var visible: Boolean
}
