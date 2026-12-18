package karakum.csstype

import karakum.common.ConversionResult
import karakum.common.JsUnionConverter.sealedUnionBody

internal class Constant(
    private val value: String,
    private val type: String,
) {
    operator fun invoke(): ConversionResult =
        ConversionResult(
            name = type,
            body = sealedUnionBody(type, listOf(value)),
        )
}
