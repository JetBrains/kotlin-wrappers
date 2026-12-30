package react

import react.jsx.runtime.ElementData
import react.jsx.runtime.ElementDataWithBuilder
import react.jsx.runtime.jsx

// for compiler plugins
internal fun setDefaultKey(
    builder: ChildrenBuilder,
    key: Key,
) {
    builder.setDefaultKey(key)
}

// TEMP
// @ReactDsl
class ChildrenBuilder {
    private var _defaultKey: Key? = null
    private var _children: ReactNodeArray? = null

    internal fun getDefaultKey(): Key? {
        val key: Key? = _defaultKey
        _defaultKey = null
        return key
    }

    internal fun setDefaultKey(
        key: Key,
    ) {
        _defaultKey = key
    }

    internal fun build(): ReactNodeArray? {
        // TODO: cleanup?
        return _children
    }

    internal fun add(
        node: ReactNode?,
    ) {
        val children = _children
        if (children != null) {
            children.push(node)
        } else {
            _children = ReactNodeArray(node)
        }
    }

    internal fun <P : Props> add(
        type: ElementType<P>,
        data: ElementData<P>,
    ) {
        add(jsx(type, data))
    }
}

context(builder: ChildrenBuilder)
operator fun String?.unaryPlus() {
    builder.add(ReactNode(this))
}

context(builder: ChildrenBuilder)
operator fun Char.unaryPlus() {
    builder.add(ReactNode(this))
}

@ElementBuilder
context(builder: ChildrenBuilder)
operator fun <P : Props> ElementType<P>.invoke() {
    builder.add(
        type = this,
        data = ElementData(key = builder.getDefaultKey(), jsxMode = true),
    )
}

@ElementBuilder
@Suppress("INVISIBLE_REFERENCE")
@kotlin.internal.LowPriorityInOverloadResolution
context(builder: ChildrenBuilder)
operator fun <P : Props> ElementType<P>.invoke(
    block: P.() -> Unit,
) {
    builder.add(
        type = this,
        data = ElementData(builder.getDefaultKey(), block),
    )
}

@ElementBuilder
context(builder: ChildrenBuilder)
operator fun <P : PropsWithChildren> ElementType<P>.invoke(
    block: context(ChildrenBuilder) P.() -> Unit,
) {
    builder.add(
        type = this,
        data = ElementDataWithBuilder(builder.getDefaultKey(), block),
    )
}

@ElementBuilder
context(builder: ChildrenBuilder)
operator fun <T> Provider<T>.invoke(
    value: T,
    block: context(ChildrenBuilder) () -> Unit,
) {
    builder.add(
        type = this,
        data = ElementDataWithBuilder(builder.getDefaultKey()) {
            this.value = value
            // TEMP
            // block()
        },
    )
}
