// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Destination box and source layout of {@link updateTextureRegion}. Plain mutable state: keep one per call
 * site and update its fields, so a per-frame upload allocates nothing.
 */

@JsPlainObject
external interface TextureRegion {
    /** Destination origin in texels. Default 0. */

    var x: Double?
    var y: Double?

    /** First destination array layer. Default 0. */

    var layer: Double?
    var mipLevel: Double?
    var width: Double
    var height: Double

    /** Number of consecutive array layers written. Default 1. */

    var layerCount: Double?

    /** Source bytes between two block rows. Queue writes require no byte alignment. */

    var bytesPerRow: Double

    /** Source block rows between two layers. Default `height / blockHeight`. */

    var rowsPerImage: Double?

    /** Source byte offset inside `data`. Default 0. */

    var dataOffset: Double?
}
