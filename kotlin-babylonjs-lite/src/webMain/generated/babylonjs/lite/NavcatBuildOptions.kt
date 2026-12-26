// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Physical solo-mesh settings; radius/height/climb are converted to voxel counts. */

@JsPlainObject
external interface NavcatBuildOptions {
    var cellSize: Double?
    var cellHeight: Double?
    var agentRadius: Double?
    var agentHeight: Double?
    var maxClimb: Double?
    var maxSlope: Double?
    var minRegionArea: Double?
    var mergeRegionArea: Double?
    var maxSimplificationError: Double?
    var maxEdgeLength: Double?
    var maxVerticesPerPoly: Double?
    var detailSampleDistance: Double?
    var detailSampleMaxError: Double?
}
