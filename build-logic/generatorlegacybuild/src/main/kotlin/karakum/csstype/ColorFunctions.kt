package karakum.csstype

import karakum.common.ConversionResult

private val RGB_PARAMETERS = arrayOf(
    "red" to "Int",
    "green" to "Int",
    "blue" to "Int",
    "`/`" to "Slash",
    "alpha" to "Double",
)

private val OKLCH_PARAMETERS = arrayOf(
    "l" to PERCENTAGE,
    "c" to "Double",
    "h" to "Double",
    "`/`" to "Slash",
    "a" to "Double",
)

internal fun colorFunctions(): Sequence<ConversionResult> =
    sequenceOf<ConversionResult>()
        .plus(
            sequenceOf(3, 5)
                .map { RGB_PARAMETERS.take(it).toTypedArray() }
                .map { parameters ->
                    function(
                        name = "rgb",
                        kdocGroup = "color_value",
                        returnType = COLOR,
                        parameters = parameters,
                        delimiter = " ",
                    )
                },
        )
        .plus(
            sequenceOf(3, 5)
                .map { OKLCH_PARAMETERS.take(it).toTypedArray() }
                .map { parameters ->
                    function(
                        name = "oklch",
                        kdocGroup = "color_value",
                        returnType = COLOR,
                        parameters = parameters,
                        delimiter = " ",
                    )
                },
        )
        .mergeFunctions()
