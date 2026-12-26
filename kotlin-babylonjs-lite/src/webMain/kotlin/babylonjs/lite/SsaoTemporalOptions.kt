// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface SsaoTemporalOptions {
    /** Initial reconstruction state. Default true; change task.temporal.enabled for live toggles. */

    var enabled: Boolean?

    /** Previous-minus-current NDC XY / 2, Y up. Omit only for static geometry. */

    var velocityTexture: RenderTarget?

    /** RGBA velocity Z contains previous positive view depth. Default false. */

    var velocityHasPreviousDepth: Boolean?

    /** Maximum accumulated history samples, 1..16 (the native reconstruction length). Default 16. */

    var historySamples: Double?
}
