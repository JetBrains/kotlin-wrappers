// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Result of a successful {@link pickBillboardSprite} hit (re-exported from the public picker). */

@JsPlainObject
external interface BillboardPickInfo {
    /** The billboard system that owns the hit sprite. */

    var system: BillboardSpriteSystem<BillboardOrientation>

    /** Index-API slot of the hit sprite within `system` (the value returned by `addBillboardSpriteIndex`). */

    var spriteIndex: Double

    /** World-space hit point reconstructed from the pick depth, or `null` if it could not be reconstructed. */

    var pickedPoint: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Distance from the camera to `pickedPoint`, or `0` when unavailable. */

    var distance: Double
}
