// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createComputeStorageTexture2D}. */

@JsPlainObject
external interface ComputeStorageTexture2DOptions {
    val width: Double
    val height: Double
    val format: String /* "rgba8unorm" | "rgba8snorm" | "rgba16float" | "r32float" | "rgba32float" */
    val label: String?

    /** Material-side V flip for Y-up UVs. Default true. */

    val invertY: Boolean?
}
