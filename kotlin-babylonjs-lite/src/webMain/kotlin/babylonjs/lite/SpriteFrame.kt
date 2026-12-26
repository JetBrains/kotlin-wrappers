// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** A single frame in an atlas. UVs in [0,1]; pivot in [0,1] of the frame. */

@JsPlainObject
external interface SpriteFrame {
    val name: String?
    val uvMin: js.array.Tuple2<JsNumber, JsNumber>
    val uvMax: js.array.Tuple2<JsNumber, JsNumber>
    val sourceSizePx: js.array.Tuple2<JsNumber, JsNumber>
    val pivot: js.array.Tuple2<JsNumber, JsNumber>
}
