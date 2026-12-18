// Automatically generated - do not modify!

@file:Suppress(
    "NESTED_CLASS_IN_EXTERNAL_INTERFACE",
)

package web.cssom

import seskar.js.JsValue

sealed external interface Color :
    ColorType {
    companion object {
        @JsValue("transparent")
        val transparent: Color

        @JsValue("currentColor")
        val currentColor: Color
    }
}
