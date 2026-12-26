// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface GaussianSplatStreamOptions {
    var maxSplats: Double?

    /** Immutable GPU working-set capacity. Defaults to maxSplats and must be at least maxSplats. */

    var maxCapacitySplats: Double?
    var maxGpuBytes: Double?
    var maxCpuBytes: Double?
    var maxConcurrentRequests: Double?
    var maxConcurrentDecodes: Double?
    var screenError: Double?
    var lodHysteresis: Double?

    /** Minimum dwell after an accepted displayed LOD replacement. Zero disables dwell. */

    var lodCooldownMs: Double?
    var maxRetries: Double?
    var signal: (web.abort.AbortSignal)?
}
