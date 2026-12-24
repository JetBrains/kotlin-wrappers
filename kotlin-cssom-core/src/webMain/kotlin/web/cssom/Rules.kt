package web.cssom

import js.objects.Record
import js.objects.unsafeJso
import js.reflect.unsafeCast
import kotlinx.js.JsPlainObject

@JsPlainObject
external interface Rules<T : JsAny>

inline operator fun <T : JsAny> Rules<T>.set(
    key: Selector,
    value: T,
) {
    unsafeSet(key, value)
}

@PublishedApi
internal inline fun <T : JsAny> Rules<T>.unsafeSet(
    key: Selector,
    value: JsAny,
) {
    unsafeCast<Record<Selector, JsAny>>(this)[key] = value
}

inline fun <T : JsAny> Rules(
    block: Rules<T>.() -> Unit,
): Rules<T> =
    unsafeJso(block)

context(rules: Rules<T>)
inline fun <T : JsAny> `@container`(
    query: ContainerQuery,
    block: T.() -> Unit,
) {
    rules[Selector("@container $query")] = unsafeJso(block)
}

context(rules: Rules<T>)
inline fun <T : JsAny> `@container`(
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
    rules.unsafeSet(Selector("@font-face"), unsafeJso(block))
}

context(rules: Rules<T>)
inline fun <T : JsAny> `@media`(
    query: MediaQuery,
    block: T.() -> Unit,
) {
    rules[Selector("@media $query")] = unsafeJso(block)
}

context(rules: Rules<T>)
inline fun <T : JsAny> `@view-transition`(
    block: ViewTransition.() -> Unit,
) {
    rules.unsafeSet(Selector("@view-transition"), unsafeJso(block))
}

context(rules: Rules<T>)
inline operator fun <T : JsAny> Selector.invoke(
    block: T.() -> Unit,
) {
    rules[this] = unsafeJso(block)
}

context(rules: Rules<T>)
inline operator fun <T : JsAny> SelectorFactory.invoke(
    selector: Selector,
    block: T.() -> Unit,
) {
    "$this($selector)"(block)
}

context(rules: Rules<T>)
inline operator fun <T : JsAny> SelectorFactory.invoke(
    selector: String,
    block: T.() -> Unit,
) {
    "$this($selector)"(block)
}

context(_: Rules<T>)
inline operator fun <T : JsAny> ClassName.invoke(
    block: T.() -> Unit,
) {
    Selector(".$this")(block)
}

context(_: Rules<T>)
inline operator fun <T : JsAny> String.invoke(
    block: T.() -> Unit,
) {
    Selector(this)(block)
}

context(_: Rules<T>)
inline fun <T : JsAny> and(
    className: ClassName,
    block: T.() -> Unit,
) {
    Selector("&.$className")(block)
}
