// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Optional configuration for a billboard sprite system. */

@JsPlainObject
external interface BillboardSpriteSystemOptions {
    var capacity: Double?
    var blendMode: BillboardBlendMode?
    var alphaCutoff: Double?
    var opacity: Double?
    var visible: Boolean?
    var order: Double?

    /** Optional opt-in custom fragment shader (from `createBillboardCustomShader`). */

    var customShader: BillboardCustomShader?
}
