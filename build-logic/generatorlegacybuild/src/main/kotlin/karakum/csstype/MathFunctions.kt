package karakum.csstype

import karakum.common.ConversionResult

internal fun mathFunctions(): Sequence<ConversionResult> =
    sequenceOf(
        function(
            name = "clamp",
            kdocGroup = "",
            returnType = LENGTH,
            parameters = arrayOf(
                "min" to LENGTH,
                "value" to LENGTH,
                "max" to LENGTH,
            ),
        ),
        function(
            name = "max",
            kdocGroup = "",
            returnType = LENGTH,
            parameters = arrayOf(
                "values" to LENGTH,
            ),
        ),
        function(
            name = "min",
            kdocGroup = "",
            returnType = LENGTH,
            parameters = arrayOf(
                "values" to LENGTH,
            ),
        ),
    )
