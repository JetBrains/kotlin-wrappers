// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Decision for one frame. `refit` implies `renderDynamic`. */

@JsPlainObject
external interface CsmRefitDecision {
    /** Recompute cascades, re-render the static cache, then copy + overlay. */

    var refit: Boolean

    /** Copy the cache into the live map and re-render the dynamic overlay. When both flags
     *  are false the frame does nothing at all: the live map already holds correct depth. */

    var renderDynamic: Boolean
}
