// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of one overdraw-cost measurement. */

@JsPlainObject
external interface OverdrawCostMeasure {
    /** Probe target size in pixels (the task target's size). */

    var width: Double
    var height: Double

    /** MSAA sample count the task renders with. */

    var sampleCount: Double

    /** Bindings replayed (visible opaque + direct + transparent). */

    var bindings: Double

    /** Median GPU ms of the as-shipped replay (fresh depth — overdraw included). */

    var msAsIs: Double

    /** Median GPU ms of the visible-only replay (pre-resolved depth — the perfect-prepass floor). */

    var msVisibleOnly: Double

    /** msAsIs − msVisibleOnly: GPU ms currently spent shading fragments that lose the depth test. */

    var overdrawMs: Double

    /** msAsIs / msVisibleOnly — 1.0 means no overdraw cost at all. */

    var ratio: Double

    /** Median GPU ms of the front-to-back-sorted replay (per-draw sort, transparents untouched). */

    var msFrontToBack: Double

    /** msAsIs − msFrontToBack: what a plain draw sort would collect of the overdraw budget. */

    var sortGainMs: Double

    /** Number of repeats the medians are taken over. */

    var repeats: Double
}
