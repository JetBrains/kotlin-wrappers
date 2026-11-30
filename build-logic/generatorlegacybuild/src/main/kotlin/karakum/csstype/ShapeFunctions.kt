package karakum.csstype

import karakum.common.ConversionResult

internal fun shapeFunctions(): ConversionResult {
    val declarations = circleFunctions()
        .plus(ellipseFunctions())
        .plus(insetFunctions())
        .plus(pathFunctions())
        .plus(rectFunctions())
        .plus(xywhFunctions())
        .plus(polygonFunctions())

    return ConversionResult(
        name = "Shape.functions",
        body = declarations.joinToString("\n\n"),
    )
}

private val R = "r" to SHAPE_RADIUS
private val RX = "rx" to SHAPE_RADIUS
private val RY = "ry" to SHAPE_RADIUS

private val C = "c" to GEOMETRY_POSITION
private val CX = "cx" to GEOMETRY_POSITION
private val CY = "cy" to GEOMETRY_POSITION

private fun circleFunctions(): Sequence<String> =
    sequenceOf(
        emptyList(),
        listOf(R),
        listOf(R, C),
        listOf(R, CX, CY),
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = "circle",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }

private fun ellipseFunctions(): Sequence<String> =
    sequenceOf(
        emptyList(),
        listOf(RX, RY),
        listOf(RX, RY, C),
        listOf(RX, RY, CX, CY),
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = "ellipse",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }

private val ROUND_PARAMETERS = listOf(
    "round" to "Round",
    "borderRadius" to LENGTH,
)

private fun insetFunctions(): Sequence<String> {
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
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }
}

private val D = "d" to STRING
private val FILL_RULE = "fillRule" to "FillRule"

private fun pathFunctions(): Sequence<String> =
    sequenceOf(
        listOf(D),
        listOf(FILL_RULE, D),
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = "path",
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = ",",
            )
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

private fun rectFunctions(): Sequence<String> =
    roundedRectFunctions("rect", RECT_PARAMETERS)

private fun xywhFunctions(): Sequence<String> =
    roundedRectFunctions("xywh", XYWH_PARAMETERS)

private fun roundedRectFunctions(
    name: String,
    parameters: List<Pair<String, String>>,
): Sequence<String> =
    sequenceOf(
        parameters,
        parameters + ROUND_PARAMETERS,
    ).map { it.toTypedArray() }
        .map { parameters ->
            function(
                name = name,
                returnType = BASIC_SHAPE,
                parameters = parameters,
                delimiter = " ",
            )
        }

private val POINTS = "points" to "Pair<$LENGTH, $LENGTH>"

private val POLYGON_ROUND_PARAMETERS = listOf(
    "round" to ROUND,
    "radius" to LENGTH,
)

private fun polygonFunctions(): Sequence<String> =
    sequenceOf(
        emptyList(),
        listOf(FILL_RULE),
        POLYGON_ROUND_PARAMETERS,
        listOf(FILL_RULE) + POLYGON_ROUND_PARAMETERS,
    ).map { header ->
        function(
            name = "polygon",
            returnType = BASIC_SHAPE,
            parameters = arrayOf(POINTS),
            delimiter = ",",
            header = header.toTypedArray(),
        )
    }
