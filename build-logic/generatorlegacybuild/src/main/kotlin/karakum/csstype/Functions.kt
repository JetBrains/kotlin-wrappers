package karakum.csstype

import karakum.common.ConversionResult

internal fun getFunctions(): Sequence<ConversionResult> =
    sequenceOf<ConversionResult>()
        .plus(transformFunctions())
        .plus(mathFunctions())
        .plus(filterFunctions())
        .plus(colorFunctions())
        .plus(gradientFunctions())
        .plus(referenceFunctions())
        .plus(gridFunctions())
        .plus(shapeFunctions())

internal fun Sequence<ConversionResult>.mergeFunctions(): Sequence<ConversionResult> =
    groupBy { it.name }
        .map { (name, results) ->
            ConversionResult(
                name = name,
                body = results.joinToString("\n\n") { it.body },
            )
        }
        .asSequence()
