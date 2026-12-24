package karakum.csstype

import karakum.common.ConversionResult

internal fun SizeAdjust(): ConversionResult =
    ConversionResult(
        name = "SizeAdjust",
        body = "typealias SizeAdjust = $PERCENTAGE",
    )
