// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Half-resolution geometry inputs, estimation and temporal reconstruction, with full-size output. */

@JsPlainObject
external interface SsaoHalfResolutionSettings {
    var enabled: Boolean

    /** Whether Half is active; targets smaller than 320x224 retain Full resolution. */

    val active: Boolean
}
