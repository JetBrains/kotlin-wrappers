// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Accumulation progress for the most recently rendered view. */

@JsPlainObject
external interface GaussianPointSplattingProgress {
    /** Frames dispatched since accumulation was last invalidated; stops growing once converged. */

    val renderedFrameCount: Double

    /** Completed per-pixel samples, saturating at maxAccumFrames when accumulation converges and compute stops. */

    val accumulatedSamples: Double
    val accumulationVersion: Double
    val pixelCycleLength: Double
}
