// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Editable analytic fog beyond the froxel volume. */

@JsPlainObject
external interface VolumetricFogFarField {
    /** Largest opacity the far fog may add, in [0, 1]. Default 1. */

    var maxOpacity: Double

    /** Distance along the view ray at which sky pixels (cleared depth) stop accumulating far fog. Default Infinity. */

    var skyDistance: Double
}
