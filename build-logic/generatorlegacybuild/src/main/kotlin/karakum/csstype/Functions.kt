package karakum.csstype

import karakum.common.ConversionResult

internal fun getFunctions(): Sequence<ConversionResult> =
    sequenceOf<ConversionResult>()
        .plus(transformFunctions())
        .plus(mathFunctions())
        .plus(filterFunctions())
        .plus(colorFunctions())
        .plus(referenceFunctions())
        .plus(gridFunctions())
        .plus(shapeFunctions())
