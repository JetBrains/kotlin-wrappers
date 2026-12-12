package karakum.browser

fun getCollectionOverrides(name: String): String? {
    val collectionName = name.substringBefore("<", "")
        // TEMP
        .substringBefore(".")

    val typeParameters = name
        .substringAfter("<", "")
        .substringBeforeLast(">", "")

    val template = TEMPLATE_MAP[collectionName]
        ?: return null

    val overrides = template
        .replace("%T_P%", typeParameters)

    return "/* `${collectionName}` overrides */\n\n$overrides"
}

private val TEMPLATE_MAP = mapOf(
    "AsyncIterable" to """
    @NoSymbolSupportOnWasm
    override fun `[@@asyncIterator]`(): AsyncIterator<%T_P%>
    """.trimIndent(),

    "AsyncMapLike" to """
    @NoSymbolSupportOnWasm
    override fun `[@@asyncIterator]`(): AsyncIterator<Tuple2<%T_P%>>
    """.trimIndent(),
)
