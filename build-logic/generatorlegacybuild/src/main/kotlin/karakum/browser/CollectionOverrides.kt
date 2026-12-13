package karakum.browser

fun getCollectionOverrides(
    name: String,
    parentName: String,
): String? {
    val collectionName = parentName.substringBefore("<", "")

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

    val excluded = when (name) {
        "MediaKeyStatusMap",
        "URLSearchParams",
            -> setOf(
            "val size:",
            "fun get(",
            "fun has(",
        )

        "WGSLLanguageFeatures",
        "GPUSupportedFeatures",
            -> setOf(
            "fun forEach(",
        )

        else -> emptySet()
    }

    if (excluded.isNotEmpty()) {
        overrides = overrides
            .splitToSequence("\n")
            .filter { line -> excluded.none { it in line } }
            .joinToString("\n")
    }

    // TEMP
    if (name == "XRInputSourceArray")
        overrides = "override val length: Int\n$overrides"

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
    override fun entries(): JsIterator<Tuple2<JsInt, %T_P%>>
    override fun forEach(action: (item: %T_P%) -> Unit)
    override fun keys(): JsIterator<JsInt>
    override fun values(): JsIterator<%T_P%>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),

    "ReadonlySet" to """
    override val size: Int
    override fun entries(): JsIterator<Tuple2<%T_P%, %T_P%>>
    override fun forEach(action: (item: %T_P%) -> Unit)
    override fun has(key: %T_P%): Boolean
    override fun keys(): JsIterator<%T_P%>
    override fun values(): JsIterator<%T_P%>

    @NoSymbolSupportOnWasm
    override fun `[@@iterator]`(): JsIterator<%T_P%>
    """.trimIndent(),

    "MutableSetLike" to """
    override val size: Int
    override fun add(value: %T_P%)
    override fun clear()
    override fun delete(value: %T_P%): Boolean
    override fun entries(): JsIterator<Tuple2<%T_P%, %T_P%>>
    override fun forEach(action: (item: %T_P%) -> Unit)
    override fun has(key: %T_P%): Boolean
    override fun keys(): JsIterator<%T_P%>
    override fun values(): JsIterator<%T_P%>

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
