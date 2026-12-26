// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Timestamps written into one command encoder and resolved there, in execution order. */

@JsPlainObject
external interface ComputeTimestamps {
    val marks: js.array.ReadonlyArray<ComputeTimestamp>

    /** Timestamps beyond the query's capacity, which were not written. */

    val dropped: Double

    /**
     * The set was not read back because earlier readbacks were still being mapped (at most three at once), so
     * `marks` is empty. Distinct from `dropped`, which counts timestamps beyond the capacity of a set that was read.
     */

    val saturated: Boolean
}
