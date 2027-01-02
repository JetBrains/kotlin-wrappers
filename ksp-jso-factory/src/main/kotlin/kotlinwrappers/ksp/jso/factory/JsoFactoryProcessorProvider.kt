package kotlinwrappers.ksp.jso.factory

import com.google.devtools.ksp.processing.*
import com.google.devtools.ksp.symbol.*

class JsoFactoryProcessorProvider : SymbolProcessorProvider {
    override fun create(environment: SymbolProcessorEnvironment): SymbolProcessor =
        JsoFactoryProcessor(environment.codeGenerator)
}

private class JsoFactoryProcessor(
    private val codeGenerator: CodeGenerator,
) : SymbolProcessor {
    override fun process(resolver: Resolver): List<KSAnnotated> {
        resolver.getSymbolsWithAnnotation("kotlinx.js.JsPlainObject")
            .filterIsInstance<KSClassDeclaration>()
            .filter { it.classKind == ClassKind.INTERFACE && Modifier.EXTERNAL in it.modifiers }
            .forEach { generateFactory(it) }

        return emptyList()
    }

    private fun generateFactory(declaration: KSClassDeclaration) {
        val file = declaration.containingFile ?: return
        val packageName = declaration.packageName.asString()
        val name = declaration.simpleName.asString()
        val parameters = declaration.typeParameters
        val arguments = parameters.joinToString { it.name.asString() }
        val type = if (parameters.isEmpty()) name else "$name<$arguments>"
        val generics = if (parameters.isEmpty()) "" else parameters.joinToString(prefix = "<", postfix = "> ") {
            val bound = it.bounds.firstOrNull()?.let { reference ->
                val type = reference.resolve()
                // KSP metadata lacks the platform declaration of JsAny. Preserve the bound for both targets.
                when (reference.toString()) {
                    "<ERROR TYPE: JsAny>" -> "JsAny"
                    "<ERROR TYPE: JsAny>?" -> "JsAny?"
                    else -> type.render()
                }
            }
            it.name.asString() + (bound?.let { " : $it" } ?: "")
        }
        val visibility = if (Modifier.INTERNAL in declaration.modifiers) "internal " else ""

        codeGenerator.createNewFile(Dependencies(false, file), packageName, "${name}.factory")
            .bufferedWriter().use { writer ->
                writer.appendLine("package $packageName")
                writer.appendLine()
                writer.appendLine("import js.objects.JsoDsl")
                writer.appendLine("import js.objects.unsafeJso")
                writer.appendLine()

                for (annotation in declaration.annotations) {
                    val marker = annotation.annotationType.resolve().declaration
                    if (marker.annotations.any { it.annotationType.resolve().declaration.qualifiedName?.asString() == "kotlin.RequiresOptIn" }) {
                        writer.appendLine("@${marker.qualifiedName!!.asString()}")
                    }
                }

                writer.write(
                    """
                    ${visibility}inline fun $generics$name(
                        block: @JsoDsl $type.() -> Unit,
                    ): $type =
                        unsafeJso(block)

                    """.trimIndent(),
                )
            }
    }
}

private fun KSType.render(): String = buildString {
    append(if (declaration is KSTypeParameter) declaration.simpleName.asString() else declaration.qualifiedName!!.asString())
    if (arguments.isNotEmpty()) {
        append(arguments.joinToString(prefix = "<", postfix = ">") { it.type?.resolve()?.render() ?: "*" })
    }
    if (isMarkedNullable) append("?")
}
