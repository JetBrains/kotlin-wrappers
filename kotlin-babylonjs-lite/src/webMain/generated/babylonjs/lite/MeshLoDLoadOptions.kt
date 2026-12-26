// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link loadMeshLoD}. All numeric limits are validated before any
 *  network work begins; invalid values throw `MLOD_INVALID_OPTION`. */

@JsPlainObject
external interface MeshLoDLoadOptions {
    val screenSpaceError: Double?
    val lodHysteresis: Double?
    val residencyHoldFrames: Double?
    val obsoleteRequestGraceFrames: Double?
    val cacheBudgetBytes: Double?
    val cacheCapacityBytes: Double?
    val cpuPageCacheBytes: Double?
    val maxConcurrentRequests: Double?
    val retryCount: Double?
    val retryDelaysMs: (js.array.ReadonlyArray<JsNumber>)?
    val selectionMode: MeshLoDSelectionMode?
    val request: MeshLoDRequestOptions?
    val signal: (web.abort.AbortSignal)?
}
