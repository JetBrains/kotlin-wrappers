package web.css.painting

import js.array.ReadonlyArray
import web.cssom.PropertyName
import web.experimental.ExperimentalWebApi

@ExperimentalWebApi
internal external interface PaintStatic {
    var inputProperties: ReadonlyArray<PropertyName<*>>?
    var inputArguments: ReadonlyArray<JsString>?
    var contextOptions: PaintRenderingContext2DSettings?
}
