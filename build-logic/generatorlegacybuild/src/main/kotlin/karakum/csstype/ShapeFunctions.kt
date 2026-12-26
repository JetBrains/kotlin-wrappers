package karakum.csstype

import karakum.common.ConversionResult

internal fun shapeFunctions(): Sequence<ConversionResult> =
    circleFunctions()
        .plus(ellipseFunctions())
        .plus(insetFunctions())
        .plus(rectFunctions())
        .plus(xywhFunctions())

private val R = "r" to SHAPE_RADIUS
private val RX = "rx" to SHAPE_RADIUS
private val RY = "ry" to SHAPE_RADIUS

private val C = "c" to GEOMETRY_POSITION
private val CX = "cx" to GEOMETRY_POSITION
private val CY = "cy" to GEOMETRY_POSITION

private val AT_PARAMETER = "at" to AT

private fun circleFunctions(): Sequence<ConversionResult> =
    sequenceOf(
        emptyList(),
        listOf(R),
        listOf(R, AT_PARAMETER, C),
        listOf(R, AT_PARAMETER, CX, CY),
        listOf(AT_PARAMETER, C),
        listOf(AT_PARAMETER, CX, CY),
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = "circle",
                kdocGroup = "basic-shape",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }
        .mergeFunctions()

private fun ellipseFunctions(): Sequence<ConversionResult> =
    sequenceOf(
        emptyList(),
        listOf(RX, RY),
        listOf(RX, RY, AT_PARAMETER, C),
        listOf(RX, RY, AT_PARAMETER, CX, CY),
        listOf(AT_PARAMETER, C),
        listOf(AT_PARAMETER, CX, CY),
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = "ellipse",
                kdocGroup = "basic-shape",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }
        .mergeFunctions()

private val ROUND_PARAMETERS = listOf(
    "round" to ROUND,
    "borderRadius" to BORDER_RADIUS,
)

private fun insetFunctions(): Sequence<ConversionResult> {
    val basicParameters = LAYOUT_PARAMETERS
        .map { it.map { it to LENGTH } }

    val roundParameters = LAYOUT_PARAMETERS
        .map { it.map { it to LENGTH } }
        .map { it + ROUND_PARAMETERS }

    return (basicParameters + roundParameters)
        .asSequence()
        .map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = "inset",
                kdocGroup = "basic-shape",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }
        .mergeFunctions()
}

private val RECT_PARAMETERS = listOf(
    "top" to AUTO_LENGTH,
    "right" to AUTO_LENGTH,
    "bottom" to AUTO_LENGTH,
    "left" to AUTO_LENGTH,
)

private val XYWH_PARAMETERS = listOf(
    "x" to LENGTH,
    "y" to LENGTH,
    "width" to LENGTH,
    "height" to LENGTH,
)

private fun rectFunctions(): Sequence<ConversionResult> =
    roundedRectFunctions("rect", RECT_PARAMETERS)

private fun xywhFunctions(): Sequence<ConversionResult> =
    roundedRectFunctions("xywh", XYWH_PARAMETERS)

private fun roundedRectFunctions(
    name: String,
    parameters: List<Pair<String, String>>,
): Sequence<ConversionResult> =
    sequenceOf(
        parameters,
        parameters + ROUND_PARAMETERS,
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = name,
                kdocGroup = "basic-shape",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }
        .mergeFunctions()
