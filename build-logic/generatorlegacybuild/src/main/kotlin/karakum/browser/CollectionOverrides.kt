package karakum.browser

fun getCollectionOverrides(
    name: String,
    parentName: String,
): String? {
    val collectionName = parentName.substringBefore("<", "")
        // TEMP
        .substringBefore(".")

    val template = TEMPLATE_MAP[collectionName]
        ?: return null

    val typeParameters = parentName
        .substringAfter("<", "")
        .substringBeforeLast(">", "")

    var overrides = mapOf(
        "%T_P%" to typeParameters,
        "%K%" to typeParameters.substringBefore(", ", ""),
        "%V%" to typeParameters.substringAfter(", ", ""),
    ).filter { it.value.isNotEmpty() }
        .mapValues { it.value.takeIf { it != "String" } ?: "JsString" }
        .asSequence()
        .fold(template) { acc, (key, value) ->
            acc.replace(key, value)
        }

    if (name == "MediaKeyStatusMap" || name == "URLSearchParams") {
        overrides = overrides
            .splitToSequence("\n")
            .filter { "val size:" !in it }
            .filter { "fun get(" !in it }
            .filter { "fun has(" !in it }
            .joinToString("\n")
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
    override fun entries(): JsIterator<Tuple2<%K%, %V%>>
    override fun forEach(action: (value: %V%, key: %K%) -> Unit)
    override fun keys(): JsIterator<%K%>
    override fun values(): JsIterator<%V%>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    "ReadonlyMap" to """
    override val size: Int
    override fun entries(): JsIterator<Tuple2<%K%, %V%>>
    override fun forEach(action: (value: %V%, key: %K%) -> Unit)
    override fun get(key: %K%): %V%?
    override fun has(key: %K%): Boolean
    override fun keys(): JsIterator<%K%>
    override fun values(): JsIterator<%V%>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    "MutableMapLike" to """
    override val size: Int
    override fun clear()
    override fun delete(key: %K%): Boolean
    override fun entries(): JsIterator<Tuple2<%K%, %V%>>
    override fun forEach(action: (value: %V%, key: %K%) -> Unit)
    override fun get(key: %K%): %V%?
    override fun has(key: %K%): Boolean
    override fun keys(): JsIterator<%K%>
    override fun set(key: %K%, value: %V%)
    override fun values(): JsIterator<%V%>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<Tuple2<%T_P%>>
    """.trimIndent(),

    // workaround

    "HTMLCollectionBase" to """
    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),
)
