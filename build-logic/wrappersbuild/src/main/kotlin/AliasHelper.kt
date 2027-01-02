import org.gradle.api.Project
import org.gradle.api.plugins.ExtensionAware

fun Project.AliasHelper(): AliasHelper =
    AliasHelper(this)

class AliasHelper
internal constructor(
    project: ExtensionAware,
) {
    private val npmScopes = project
        .allNpmDependencies
        .asSequence()
        .filter { it.startsWith("@") }
        .map { it.substringBefore("/") }
        .map { it.removePrefix("@") }
        .plus("muix")
        .toSet()

    fun getAlias(
        libraryName: String,
    ): String {
        val nameSource: String
        val group: String?

        when {
            libraryName.startsWith("kotlin-") -> {
                val source = libraryName.removePrefix("kotlin-")
                group = source
                    .substringBefore("-", "")
                    .takeIf { it in npmScopes }

                nameSource = if (group != null) {
                    source.substringAfter("-")
                } else source
            }

            libraryName.startsWith("ksp-") -> {
                group = "ksp"
                nameSource = libraryName.removePrefix("ksp-")
            }

            else -> error("Unsupported library name: $libraryName")
        }

        val name = nameSource.replace(
            regex = Regex("""-(\w)"""),
            transform = { it.groupValues[1].uppercase() },
        )

        return listOfNotNull(group, name)
            .joinToString("-")
    }
}
