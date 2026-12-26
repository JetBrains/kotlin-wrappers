// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createClusteredLightContainer}. */

@JsPlainObject
external interface ClusteredLightContainerOptions {
    /** Number of cluster tiles across the screen horizontally. Default `64`. */

    var horizontalTiles: Double?

    /** Number of cluster tiles across the screen vertically. Default `64`. */

    var verticalTiles: Double?

    /** Number of depth slices used to bin lights along view-space Z. Default `16`. */

    var zSlices: Double?
}
