// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Flip-Y / premultiply overrides for {@link updateDynamicTexture}. */

@JsPlainObject
external interface DynamicTextureUpdateOptions {
    /** Flip Y during upload. Default true (matches the Babylon.js Y-up convention,
     *  so a canvas drawn top-down samples upright with no per-material flag). */

    var invertY: Boolean?

    /** Treat the destination as premultiplied-alpha. Default false (straight RGBA). */

    var premultiplyAlpha: Boolean?
}
