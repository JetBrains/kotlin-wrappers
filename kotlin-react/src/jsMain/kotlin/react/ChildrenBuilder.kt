@file:Suppress(
    "WRONG_BODY_OF_EXTERNAL_DECLARATION",
    "WRONG_EXTERNAL_DECLARATION",
    "EXTENSION_FUNCTION_IN_EXTERNAL_DECLARATION",
    "INLINE_EXTERNAL_DECLARATION",
    "NON_ABSTRACT_MEMBER_OF_EXTERNAL_INTERFACE",
    "DECLARATION_CANT_BE_INLINED",
)

package react

import js.reflect.Reflect.deleteProperty
import js.symbol.Symbol
import react.jsx.runtime.ElementData
import react.jsx.runtime.jsx

// builder children
private val BUILDER_CHILDREN: Symbol = Symbol("@@builder-children")

private inline var ChildrenBuilder.builderChildren: ReactNodeArray?
    get() = asDynamic()[BUILDER_CHILDREN]
    set(value) {
        asDynamic()[BUILDER_CHILDREN] = value
    }

private fun buildChildren(builder: Any): ReactNode? {
    val children: ReactNode? = builder.asDynamic()[BUILDER_CHILDREN]
    deleteProperty(builder, BUILDER_CHILDREN)
    return children
}

internal fun Props.buildChildren(): ReactNode? =
    buildChildren(this)

// default key
private val DEFAULT_KEY: Symbol = Symbol("@@default-key")

private fun ChildrenBuilder.getDefaultKey(): Key? {
    val key: Key? = asDynamic()[DEFAULT_KEY]
    deleteProperty(this, DEFAULT_KEY)
    return key
}

// for compiler plugins
internal fun setDefaultKey(
    builder: ChildrenBuilder,
    key: Key,
) {
    builder.asDynamic()[DEFAULT_KEY] = key
}

@ReactDsl
sealed external interface ChildrenBuilder {
    inline operator fun ReactNode?.unaryPlus() {
        addChildNode(this)
    }

    inline operator fun String?.unaryPlus() {
        addChildNode(ReactNode(this))
    }

    inline operator fun Char.unaryPlus() {
        addChildNode(ReactNode(this))
    }

    inline fun <P : Props> child(
        type: ElementType<P>,
        props: P,
    ) {
        addChild(type, props)
    }

    @ElementBuilder
    inline operator fun <P : Props> ElementType<P>.invoke() {
        addChild(this)
    }

    @ElementBuilder
    inline operator fun <P : Props> ElementType<P>.invoke(
        noinline block: P.() -> Unit,
    ) {
        addChild(
            type = this,
            block = block,
        )
    }

    @ElementBuilder
    inline operator fun <T> Provider<T>.invoke(
        value: T,
        noinline block: ChildrenBuilder.() -> Unit,
    ) {
        addChild(
            provider = this,
            value = value,
            block = block,
        )
    }
}

@PublishedApi
internal fun ChildrenBuilder.addChildNode(
    node: ReactNode?,
) {
    val children = builderChildren
    if (children != null) {
        children.push(node)
    } else {
        builderChildren = ReactNodeArray(node)
    }
}

private fun <P : Props> ChildrenBuilder.addChildElement(
    type: ElementType<P>,
    data: ElementData<P>,
) {
    addChildNode(jsx(type, data))
}

@PublishedApi
internal fun <P : Props> ChildrenBuilder.addChild(
    type: ElementType<P>,
) {
    addChildElement(
        type = type,
        data = ElementData(key = getDefaultKey(), jsxMode = true),
    )
}

@PublishedApi
internal fun <P : Props> ChildrenBuilder.addChild(
    type: ElementType<P>,
    props: P,
) {
    addChildElement(
        type = type,
        // naive data
        data = ElementData(props, getDefaultKey(), true),
    )
}

@PublishedApi
internal fun <P : Props> ChildrenBuilder.addChild(
    type: ElementType<P>,
    block: P.() -> Unit,
) {
    addChildElement(
        type = type,
        data = ElementData(getDefaultKey(), block),
    )
}

@PublishedApi
internal fun <T> ChildrenBuilder.addChild(
    provider: Provider<T>,
    value: T,
    block: ChildrenBuilder.() -> Unit,
) {
    addChild(
        type = provider,
        block = {
            this.value = value
            block()
        },
    )
}
