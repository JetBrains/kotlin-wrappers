// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface GaussianSplatStreamStats {
    val phase: GaussianSplatStreamPhase
    val visibleLeaves: Double
    val coveredLeaves: Double
    val targetLeaves: Double
    val selectedSplats: Double
    val residentFiles: Double
    val queuedFiles: Double
    val pendingRequests: Double
    val residentGpuBytes: Double
    val allocatedGpuBytes: Double
    val fetchedBytes: Double
    val firstFrameMs: Double?
    val error: (js.errors.JsError)?
}
