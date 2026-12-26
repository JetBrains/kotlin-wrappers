// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface DepthPyramidOptions {
    /** Mip-0 width — match the source depth texture. */

    var width: Double

    /** Mip-0 height — match the source depth texture. */

    var height: Double

    /** Child-texel combine: `max` (default; reverse-Z nearest-surface Hi-Z), `min` (forward-Z, or
     *  reverse-Z farthest-occluder for occlusion culling), or `nearestFarthest` (reverse-Z, both bounds). */

    var reduce: DepthPyramidReduce?
}
