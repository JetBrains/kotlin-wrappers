package react

import js.reflect.unsafeCast

external interface FC<in P : Props> :
    ComponentType<P>

fun FC(
    block: ChildrenBuilder.() -> Unit,
): FC<Props> =
    unsafeCast(
        provider = { ->
            createElementOrNull(block)
        },
    )

fun <P : Props> FC(
    block: ChildrenBuilder.(props: P) -> Unit,
): FC<P> =
    unsafeCast(
        provider = { props: P ->
            createElementOrNull { block(props) }
        },
    )
