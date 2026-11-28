package react.select

import emotion.serialize.CSSObject

external interface CSSObjectWithLabel :
    CSSObject {

    var label: String?
}
