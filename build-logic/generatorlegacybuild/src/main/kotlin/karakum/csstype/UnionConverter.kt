package karakum.csstype

import karakum.common.CommonUnionConverter.sealedUnionBody
import karakum.common.ConversionResult
import karakum.common.unionName

private const val AUTO_VALUE = "\"auto\""
private const val NORMAL_VALUE = "\"normal\""
private const val NONE_VALUE = "\"none\""
private val GEOMETRY_POSITION_ITEMS = GEOMETRY_POSITION_VALUES.map { "\"$it\"" }

private val LENGTH_UNIONS = setOf(
    "MaskPosition",
    "ObjectPosition",
    "Offset",
    "OffsetAnchor",
    "OffsetPosition",
    "PerspectiveOrigin",

    "BackgroundPosition",
    "BackgroundPositionX",
    "BackgroundPositionY",
    "TextDecorationThickness",
    "TransformOrigin",
    "VerticalAlign",

    FLEX,
    "FlexBasis",
    "Gap",
    "LetterSpacing",
    "Perspective",
    "Translate",
    "WordSpacing",

    "MaskSize",
    "BackgroundSize",

    "FontSize",
    "FontSmooth",

    "OverflowClipMargin",

    "Background",
    "Mask",

    "AnimationRange",

    "TimelineTriggerActivationRange",
    "TimelineTriggerActiveRange",
)

private val EXCLUDED_ENUMS = setOf(
    "Color",
    "LineWidth",
    "Bleed",

    "Marks",
    "LineStyle",

    "FontDisplay",
    "SpeakAs",

    GRID_LINE,
)

private val VALID_PARENT = setOf(
    "Globals",
    NAMED_COLOR,
    "TLength",
)

internal fun tryToUnion(
    name: String,
    body: String,
    enumMode: Boolean,
): List<ConversionResult> {
    var items = body
        .removePrefix("| ")
        .replace("\n|", " |")
        .split(" | ")
        .distinct()

    if (enumMode && name !in EXCLUDED_ENUMS) {
        if (!items.all { it.startsWith('"') })
            return emptyList()

        if (name == NAMED_COLOR) {
            val constants = items.toUnionValues()
                .map { inlineConstant(name = it, value = NAMED_COLOR_MAP.getValue(it), type = COLOR) }
                .joinToString("\n\n")

            return listOf(ConversionResult("named.colors", constants))
        }

        if (name == "Globals") {
            val constants = items.toUnionValues()
                .joinToString("\n\n") { inlineConstant(unionName(it), it, name) }

            return listOf(
                ConversionResult(
                    name = name,
                    body = "sealed external interface $name",
                ),
                ConversionResult(
                    name = "globals",
                    body = constants,
                ),
            )
        }

        val enumBody = sealedUnionBody(name, items.toUnionValues())
        return listOf(ConversionResult(name, enumBody))
    }

    items = items - "(string & {})"
    var parentType = items[0]

    when {
        parentType in VALID_PARENT
            -> items = items.drop(1)

        name in EXCLUDED_ENUMS
            -> parentType = ""

        else -> return emptyList()
    }

    items = when (name) {
        "TextDecoration",
            -> items - "TLength"

        FLEX,
        "MaskBorder",
            -> items - "(number & {})"

        else -> items
    }

    if (items.isEmpty())
        return emptyList()

    when {
        items[0] == "DataType.Color" && items.size >= 2 -> {
            items = items.drop(1)
            parentType = COLOR_PROPERTY
        }

        "TLength" in items && items.size >= 2 && name in LENGTH_UNIONS -> {
            items = items - "TLength"
            parentType = LENGTH_PROPERTY
        }

        "TTime" in items && items.size >= 2 -> {
            items = items - "TTime"
            parentType = TIME_PROPERTY
        }
    }

    if (!items.all { it.startsWith('"') })
        return emptyList()

    var comment = when (parentType) {
        NAMED_COLOR,
        "",
            -> ""

        else -> "// $parentType\n"
    }

    if (AUTO_VALUE in items) {
        comment += "// $AUTO\n"
        items = items - AUTO_VALUE
    }

    if (NORMAL_VALUE in items) {
        comment += "// $NORMAL\n"
        items = items - NORMAL_VALUE
    }

    if (NONE_VALUE in items) {
        comment += "// $NONE\n"
        items = items - NONE_VALUE
    }

    if (items.containsAll(GEOMETRY_POSITION_ITEMS) && (items.size - GEOMETRY_POSITION_ITEMS.size) <= 1) {
        comment += "// $GEOMETRY_POSITION\n"
        items = items - GEOMETRY_POSITION_ITEMS
    }

    if (items.isEmpty())
        return listOf(
            ConversionResult(
                name = name,
                body = comment + "sealed external interface $name",
            ),
        )

    if (name == COLOR) {
        val typeBody = sequenceOf(
            comment + "sealed external interface $name",
            factory(
                name,
                name, // TODO: remove
                parameters = arrayOf(
                    "value" to STRING,
                ),
            ),
        ).joinToString("\n\n")

        val systemColors = items.toUnionValues()
            .joinToString("\n\n") { inlineConstant(it, it, name) }

        return listOf(
            ConversionResult(
                name = name,
                body = typeBody,
            ),
            ConversionResult(
                name = "system.colors",
                body = systemColors,
            ),
        )
    }

    val content = sealedUnionBody(name, items.toUnionValues())
    return listOf(
        ConversionResult(
            name = name,
            body = comment + content,
        ),
    )
}

internal fun List<String>.toUnionValues(): List<String> =
    asSequence()
        .map { it.removeSurrounding("\"") }
        .filter { !it.startsWith("-moz-") }
        .filter { !it.startsWith("-ms-") }
        .filter { !it.startsWith("-webkit-") }
        .filter { !it.startsWith("-khtml-") }
        .filter { !it.startsWith(":-khtml-") }
        .filter { !it.startsWith(":-moz-") }
        .filter { !it.startsWith("::-moz-") }
        .filter { !it.startsWith(":-ms-") }
        .filter { !it.startsWith("::-ms-") }
        .filter { !it.startsWith(":-webkit") }
        .filter { !it.startsWith("::-webkit") }
        .toList()
