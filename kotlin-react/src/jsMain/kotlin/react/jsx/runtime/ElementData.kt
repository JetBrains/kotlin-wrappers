package react.jsx.runtime

import js.objects.Object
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

    var finalProps = props
    val finalKey = props.key ?: defaultKey

    val builderChildren = props.buildChildren()
    var jsxMode = true

    if (props.key !== undefined || builderChildren != null) {
        finalProps = Object.assign(unsafeJso(), props)
        deleteProperty(finalProps, Props::key.name)

        if (builderChildren != null) {
            val container = unsafeCast<PropsWithChildren>(finalProps)
            if (container.children != null) {
                reportError(IllegalStateException("Both `children` source options used. Prop `children` will be ignored."))
            }

            val singleBuilderChild = builderChildren
                .asNodeArrayOrNull()
                ?.singleOrNull()

            jsxMode = singleBuilderChild != null

            container.children = singleBuilderChild ?: builderChildren
        }
    }

    return ElementData(
        props = finalProps,
        key = finalKey,
        jsxMode = jsxMode,
    )
}
