package react.jsx.runtime

import js.objects.unsafeJso
import js.reflect.Reflect.deleteProperty
import js.reflect.unsafeCast
import react.*
import web.errors.reportError

internal class ElementData<out P : Props>(
    val props: P = unsafeJso(),
    key: Key?,
    val jsxMode: Boolean,
) {
    val key: Key? = key ?: undefined
}

internal fun <P : Props> ElementData(
    defaultKey: Key?,
    block: P.() -> Unit,
): ElementData<P> {
    val props = unsafeJso(block)

    val key = props.key ?: defaultKey
    if (props.key !== undefined) {
        deleteProperty(props, Props::key.name)
    }

    val builderChildren = props.buildChildren()
    var jsxMode = true

    if (builderChildren != null) {
        val container = unsafeCast<PropsWithChildren>(props)
        if (container.children != null) {
            reportError(IllegalStateException("Both `children` source options used. Prop `children` will be ignored."))
        }

        val singleBuilderChild = builderChildren
            .asNodeArrayOrNull()
            ?.singleOrNull()

        jsxMode = singleBuilderChild != null

        container.children = singleBuilderChild ?: builderChildren
    }

    return ElementData(
        props = props,
        key = key,
        jsxMode = jsxMode,
    )
}
