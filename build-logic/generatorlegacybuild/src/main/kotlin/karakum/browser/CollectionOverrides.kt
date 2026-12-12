package karakum.browser

fun getCollectionOverrides(name: String): String? {
    val collectionName = name.substringBefore("<", "")
        // TEMP
        .substringBefore(".")

    val template = TEMPLATE_MAP[collectionName]
        ?: return null

    val typeParameters = name
        .substringAfter("<", "")
        .substringBeforeLast(">", "")

    val overrides = sequenceOf(
        "%T_P%" to typeParameters,
        "%K%" to typeParameters.substringBefore(", ", ""),
        "%V%" to typeParameters.substringAfter(", ", ""),
    ).filter { it.second.isNotEmpty() }
        .fold(template) { acc, (key, value) ->
            acc.replace(key, value)
        }

    return "/* `${collectionName}` overrides */\n\n$overrides"
}

private val TEMPLATE_MAP = mapOf(
    "AsyncIterable" to """
    @NoSymbolSupportOnWasm
    override fun `[@@asyncIterator]`(): AsyncIterator<%T_P%>
    """.trimIndent(),

    "AsyncMapLike" to """
    override fun entries(): AsyncIterator<Tuple2<%K%, %V%>>
    override fun keys(): AsyncIterator<%K%>
    override fun values(): AsyncIterator<%V%>

    @NoSymbolSupportOnWasm
    override fun `[@@asyncIterator]`(): AsyncIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    "JsIterable" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),

    "ListLike" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),

    "ReadonlySet" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),

    "MutableSetLike" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),

    "MapLike" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    "ReadonlyMap" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    "MutableMapLike" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    // workaround

    "HTMLCollectionBase" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),
)
