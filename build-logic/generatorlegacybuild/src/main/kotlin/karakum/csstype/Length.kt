package karakum.csstype

import karakum.common.ConversionResult
import karakum.common.unionName

internal const val LENGTH = "Length"

private val LENGTH_LIKE_VALUES = listOf(
    "fit-content",
    "intrinsic",
    "max-content",
    "min-content",
    "min-intrinsic",
)

internal fun Length(): ConversionResult {
    val body = sequenceOf("sealed external interface $LENGTH :\n$LENGTH_TYPE")
        .plus(
            LENGTH_UNITS.map { (name, suffix) ->
                unitsExtension(LENGTH, name, suffix)
            },
        )
        .joinToString("\n\n")

    return ConversionResult(LENGTH, body)
}

internal fun LengthConstants(): ConversionResult {
    val body = LENGTH_LIKE_VALUES.joinToString("\n\n") { value ->
        val name = unionName(value)
        val type = LENGTH_TYPE + "." + name.replaceFirstChar(Char::uppercase)
        inlineConstant(name = name, value = value, type = type)
    }

    return ConversionResult("lengths", body)
}
