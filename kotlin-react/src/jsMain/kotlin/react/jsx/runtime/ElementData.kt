package react.jsx.runtime

import js.objects.unsafeJso
import js.reflect.Reflect.deleteProperty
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

    return ElementData(
        props = props,
        key = key,
        jsxMode = true,
    )
}

internal fun <P : PropsWithChildren> ElementDataWithBuilder(
    defaultKey: Key?,
    block: context(ChildrenBuilder) P.() -> Unit,
): ElementData<P> {
    val builder = ChildrenBuilder()
    val props = unsafeJso<P>()

    block(builder, props)

    val key = props.key ?: defaultKey

    if (props.key !== undefined) {
        deleteProperty(props, Props::key.name)
    }

    val builderChildren = builder.build()
    var jsxMode = true

    if (builderChildren != null) {
        if (props.children != null) {
            reportError(IllegalStateException("Both `children` source options used. Prop `children` will be ignored."))
        }

        val singleBuilderChild = builderChildren
            .asNodeArrayOrNull()
            ?.singleOrNull()

        jsxMode = singleBuilderChild != null

        props.children = singleBuilderChild ?: builderChildren
    }

    return ElementData(
        props = props,
        key = key,
        jsxMode = jsxMode,
    )
}
