// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createGridSpriteAtlas`. */

@JsPlainObject
external interface GridAtlasOptions {
    var cellWidthPx: Double
    var cellHeightPx: Double

    /** Defaults to `floor(textureWidth / cellWidthPx)`. */

    var columns: Double?

    /** Defaults to `floor(textureHeight / cellHeightPx)`. */

    var rows: Double?
    var marginPx: Double?
    var spacingPx: Double?

    /** Default `[0.5, 0.5]`. */

    var pivot: (js.array.Tuple2<JsNumber, JsNumber>)?
    var premultipliedAlpha: Boolean?
}
