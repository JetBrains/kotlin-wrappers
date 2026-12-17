package karakum.csstype

internal const val BORDER_RADIUS = "BorderRadius"

private val RADIUS_PARAMETERS = LAYOUT_PARAMETERS
    .map { names -> names.map { it to LENGTH } }

internal fun borderRadiusFactories(): String {
    val basic = RADIUS_PARAMETERS
        .drop(1)
        .map { factory(BORDER_RADIUS, it.toTypedArray()) }

    val withSlash = RADIUS_PARAMETERS
        .flatMap { horizontal ->
            RADIUS_PARAMETERS.map { vertical ->
                val verticalParameters = vertical.map { (name, type) -> "${name}2" to type }
                factory(
                    BORDER_RADIUS,
                    (horizontal + ("slash" to SLASH) + verticalParameters).toTypedArray(),
                )
            }
        }

    return (basic + withSlash).joinToString("\n\n")
}
