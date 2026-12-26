// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** One reusable draw of a render program with one immutable binding set. Counts are mutable per frame. */

@JsPlainObject
external interface RenderDraw {
    val shader: RenderShader
    val bindings: RenderBindingSet
    var enabled: Boolean
}
