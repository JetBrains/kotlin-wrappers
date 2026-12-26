// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Select exactly one subresource. All indices default to zero. */

@JsPlainObject
external interface TextureReadbackOptions {
    var mipLevel: Double?

    /** Cube face in +X, -X, +Y, -Y, +Z, -Z order. Cube textures only. */

    var face: Double?

    /** Array layer, unaffected by mip level. 2D arrays only. */

    var layer: Double?

    /** Volume slice at the selected mip level. 3D textures only. */

    var slice: Double?

    /** Reverse storage rows. Default false; material UV transforms and invertY are ignored. */

    var flipY: Boolean?
}
