package karakum.browser

import karakum.common.withDefaultLineBreaks
import java.io.File

private val ITERATOR_REGEX = Regex("""\ninterface (\w+) \{\n\s+\[Symbol.iterator]\(\): ([a-zA-Z]+)Iterator<(.+)>;""")
private val ADDITIONAL_PARENT_REGEX = Regex("""\ninterface (\w+) extends (.+?) \{\n""")

internal object IterableRegistry {
    private lateinit var map: Map<String, String>
    private lateinit var additionalParentMap: Map<String, String>

    fun fill(
        definitionsDir: File,
        vararg additionalContent: String,
    ) {
        map = definitionsDir
            .listFiles { file -> file.name.endsWith(".d.ts") }!!
            .asSequence()
            .filter { file -> file.name.startsWith("lib.es") }
            .map { it.readText() }
            .plus(additionalContent)
            .map { it.withDefaultLineBreaks() }
            .flatMap { ITERATOR_REGEX.findAll(it) }
            .map { it.groupValues }
            .associate { it[1] to it[3] }

        additionalParentMap = additionalContent
            .asSequence()
            .map { it.withDefaultLineBreaks() }
            .flatMap { ADDITIONAL_PARENT_REGEX.findAll(it) }
            .map { it.groupValues }
            .associate { it[1] to it[2] }
    }

    fun typeParameter(type: String): String? {
        if (type == "DOMTokenList")
            return "T"

        val result = map[type]
            ?: return null

        return when (result) {
            "string" -> "String"
            else -> result
        }
    }

    fun additionalParent(type: String): String? {
        if (type == "ReadableStream") {
            require(additionalParentMap[type] == null)
            return "AsyncIterable<R>"
        }

        if (type == "FileSystemDirectoryHandle") {
            require(additionalParentMap[type] == null)
            return "AsyncMapLike<String, FileSystemHandle>"
        }

        // TODO: remove after https://github.com/microsoft/TypeScript-DOM-lib-generator/issues/2621
        if (type == "RTCStatsReport") {
            require(additionalParentMap[type] == "ReadonlyMap<string, any>")
            return "ReadonlyMap<String, RTCStats>"
        }

        var result = additionalParentMap[type]
            ?: return null

        result = sequenceOf(
            "Set<" to "MutableSetLike.Mixin<",
            "Map<" to "MutableMapLike<",
            "ReadonlyMap<" to "ReadonlyMap<",
            "ReadonlySet<" to "ReadonlySet.Mixin<",
        ).fold(result) { acc, (from, to) ->
            if (acc.startsWith(from)) {
                acc.replaceFirst(from, to)
            } else acc
        }

        return result
            .replace("<string, AudioParam>", "<AudioParamName, AudioParam>")
            .replace("string", "String")
            .replace(" any>", " JsAny?>")
    }
}
