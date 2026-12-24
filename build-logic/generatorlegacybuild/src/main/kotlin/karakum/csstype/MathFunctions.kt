package karakum.csstype

import karakum.common.ConversionResult

internal fun mathFunctions(): Sequence<ConversionResult> =
    sequenceOf(
        function(
            name = "clamp",
            returnType = LENGTH,
            parameters = arrayOf(
                "min" to LENGTH,
                "value" to LENGTH,
                "max" to LENGTH,
            ),
        ),
        function(
            name = "max",
            returnType = LENGTH,
            parameters = arrayOf(
                "values" to LENGTH,
            ),
        ),
        function(
            name = "min",
            returnType = LENGTH,
            parameters = arrayOf(
                "values" to LENGTH,
            ),
        ),
    )
