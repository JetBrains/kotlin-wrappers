package web.css.painting

import js.collections.MapLike
import web.cssom.PropertyName
import web.experimental.ExperimentalWebApi

@ExperimentalWebApi
external interface Paint {
    fun paint(
        context: PaintRenderingContext2D,
        size: PaintSize,
        properties: MapLike<PropertyName<*>, JsAny>,
    )
}
