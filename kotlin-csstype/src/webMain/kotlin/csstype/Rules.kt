package csstype

import js.objects.Record
import js.objects.unsafeJso
import web.cssom.*

external interface Rules<T : Any> :
    Record<Selector, Any>

inline fun <T : Any> Rules(
    block: Rules<T>.() -> Unit,
): Rules<T> =
    unsafeJso(block)

typealias RuleBuilder<T> = Rules<T>

context(rules: Rules<T>)
inline fun <T : Any> `@container`(
    query: ContainerQuery,
    block: T.() -> Unit,
) {
    rules[Selector("@container $query")] = unsafeJso(block)
}

context(rules: Rules<T>)
inline fun <T : Any> `@container`(
    containerName: ContainerName,
    query: ContainerQuery,
    block: T.() -> Unit,
) {
    rules[Selector("@container $containerName $query")] = unsafeJso(block)
}

context(rules: Rules<*>)
inline fun `@font-face`(
    block: FontFace.() -> Unit,
) {
    rules[Selector("@font-face")] = unsafeJso(block)
}

context(rules: Rules<T>)
inline fun <T : Any> `@media`(
    query: MediaQuery,
    block: T.() -> Unit,
) {
    rules[Selector("@media $query")] = unsafeJso(block)
}

context(rules: Rules<T>)
inline fun <T : Any> `@view-transition`(
    block: ViewTransition.() -> Unit,
) {
    rules[Selector("@view-transition")] = unsafeJso(block)
}

context(rules: Rules<T>)
inline operator fun <T : Any> Selector.invoke(
    block: T.() -> Unit,
) {
    rules[this] = unsafeJso(block)
}

context(_: Rules<T>)
inline operator fun <T : Any> ClassName.invoke(
    block: T.() -> Unit,
) {
    Selector(".$this")(block)
}

context(_: Rules<T>)
inline operator fun <T : Any> String.invoke(
    block: T.() -> Unit,
) {
    Selector(this)(block)
}

context(_: Rules<T>)
inline fun <T : Any> and(
    className: ClassName,
    block: T.() -> Unit,
) {
    Selector("&.$className")(block)
}
