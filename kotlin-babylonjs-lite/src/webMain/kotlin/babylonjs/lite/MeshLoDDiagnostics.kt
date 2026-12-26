// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Live, read-only diagnostics snapshot for one asset (updated each frame). */

@JsPlainObject
external interface MeshLoDDiagnostics {
    val frameIndex: Double
    val sourceTriangleCount: Double
    val renderedTriangleCount: Double
    val selectedMeshletCount: Double
    val visibleGroupCount: Double
    val fallbackGroupCount: Double
    val maximumSelectedErrorPixels: Double
    val maximumUnmetErrorPixels: Double
    val requestedPageCount: Double
    val queuedPageCount: Double
    val inFlightPageCount: Double
    val residentPageCount: Double
    val pinnedPageCount: Double
    val terminalFailedPageCount: Double
    val downloadedBytes: Double
    val gpuCacheUsedBytes: Double
    val gpuCacheBudgetBytes: Double
    val gpuCacheCapacityBytes: Double
    val cpuPageCacheUsedBytes: Double
    val maxConcurrentRequests: Double
    val streamingPaused: Boolean
    val selectionMode: MeshLoDSelectionMode
}
