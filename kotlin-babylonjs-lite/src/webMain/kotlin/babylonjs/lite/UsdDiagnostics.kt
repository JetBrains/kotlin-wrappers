// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Import diagnostics. Missing external assets are reported by the OpenUSD resolver. */

@JsPlainObject
external interface UsdDiagnostics {
    var timings: UsdTimings /* UsdTimings & UsdDiagnostics_66 */
    var statistics: UsdStatistics
    var missingAssets: js.array.ReadonlyArray<JsString>
}
