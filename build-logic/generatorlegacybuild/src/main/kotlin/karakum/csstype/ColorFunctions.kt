package karakum.csstype

import karakum.common.ConversionResult

private val RGB_PARAMETERS = arrayOf(
    "red" to "Int",
    "green" to "Int",
    "blue" to "Int",
    "alpha" to "Double",
)

private val OKLCH_PARAMETERS = arrayOf(
    "l" to PERCENTAGE,
    "c" to "Double",
    "h" to "Double",
    "a" to "Double",
)

internal fun colorFunctions(): Sequence<ConversionResult> =
    sequenceOf(
        ConversionResult(
            name = "rgb.fun",
            body = sequenceOf(3, 4)
                .map { RGB_PARAMETERS.take(it).toTypedArray() }
                .joinToString("\n\n") { parameters ->
                    function(
                        name = "rgb",
                        returnType = COLOR,
                        parameters = parameters,
                        delimiter = " ",
                    )
                },
        ),
        ConversionResult(
            name = "oklch.fun",
            body = sequenceOf(3, 4)
                .map { OKLCH_PARAMETERS.take(it).toTypedArray() }
                .joinToString("\n\n") { parameters ->
                    function(
                        name = "oklch",
                        returnType = COLOR,
                        parameters = parameters,
                        delimiter = " ",
                    )
                },
        ),
    )
