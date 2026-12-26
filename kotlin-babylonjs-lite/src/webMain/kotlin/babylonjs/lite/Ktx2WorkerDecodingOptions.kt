// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link enableKtx2WorkerDecoding}. */

@JsPlainObject
external interface Ktx2WorkerDecodingOptions {
    /** Number of decoding workers. Default: `hardwareConcurrency - 1`, clamped to [1, 4]. */

    var workerCount: Double?
}
