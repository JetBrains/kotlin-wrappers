// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Per-layer upload options for `uploadImageToArrayLayer()` / `loadImageToArrayLayer()`. */

@JsPlainObject
external interface ArrayLayerUploadOptions {
    /** Flip Y during upload. Default true (matches Babylon.js convention). */

    var invertY: Boolean?

    /** Treat the destination as premultiplied-alpha. Default false (straight RGBA). */

    var premultiplyAlpha: Boolean?
}
