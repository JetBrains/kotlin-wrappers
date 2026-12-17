package karakum.csstype

import karakum.common.ConversionResult

internal const val SLASH = "Slash"

internal fun Slash(): ConversionResult =
    ConversionResult(
        name = SLASH,
        body = """
            sealed external interface $SLASH {
                companion object {
                    @JsValue("/")
                    val `/`: $SLASH
                }
            }
        """.trimIndent(),
    )
