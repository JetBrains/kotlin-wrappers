package karakum.csstype

import karakum.common.ConversionResult
import karakum.common.unionName

internal class Constant(
    private val value: String,
    private val type: String,
) {
    operator fun invoke(): ConversionResult =
        ConversionResult(
            name = type,
            body = "sealed external interface $type",
        )

    fun constant(): ConversionResult =
        ConversionResult(
            name = (if (value.length > 1) value else type.lowercase()) + ".val",
            body = """
                inline val ${unionName(value)}: $type
                    get() = unsafeCast("$value")
                """.trimIndent(),
        )
}
