// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A light cookie: a textured rectangle that filters the light crossing it.
 *  Plain mutable data — changes are picked up on the next frame. Seen with `right` towards the viewer's right and `up`
 *  upwards, the rectangle shows the texture region described by `uvRect`. */

@JsPlainObject
external interface LightCookie {
    val light: LightCookieLight
    var texture: Texture2D
    var position: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var right: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var up: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var uvRect: js.array.Tuple4<JsNumber, JsNumber, JsNumber, JsNumber>
    var color: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    var parent: IWorldMatrixProvider?
    var gammaSpace: Boolean
}
