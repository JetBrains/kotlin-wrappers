package react.select

import emotion.serialize.CSSObject
import kotlinx.js.JsPlainObject

@JsPlainObject
external interface CSSObjectWithLabel :
    CSSObject {

    var label: String?
}
