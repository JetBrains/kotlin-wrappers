package react

import js.reflect.unsafeCast

external interface FC<in P : Props> :
    ComponentType<P>,
    HasDisplayName

fun FC(
    block: context(ChildrenBuilder) ComponentContext.() -> Unit,
): FC<Props> =
    unsafeCast(
        provider = { ->
            createElementOrNull { block(ComponentContext) }
        },
    )

fun <P : Props> FC(
    block: context(ChildrenBuilder) ComponentContext.(props: P) -> Unit,
): FC<P> =
    unsafeCast(
        provider = { props: P ->
            createElementOrNull { block(ComponentContext, props) }
        },
    )

fun FC(
    displayName: String,
    block: context(ChildrenBuilder) ComponentContext.() -> Unit,
): FC<Props> {
    val component = FC(block)
    component.displayName = displayName
    return component
}

fun <P : Props> FC(
    displayName: String,
    block: context(ChildrenBuilder) ComponentContext.(props: P) -> Unit,
): FC<P> {
    val component = FC(block)
    component.displayName = displayName
    return component
}
