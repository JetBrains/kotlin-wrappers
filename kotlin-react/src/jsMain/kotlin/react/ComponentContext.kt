package react

import react.invoke as builderInvoke
import react.unaryPlus as builderUnaryPlus

object ComponentContext {
    context(builder: ChildrenBuilder)
    inline operator fun String?.unaryPlus() {
        builderUnaryPlus()
    }

    context(builder: ChildrenBuilder)
    inline operator fun Char.unaryPlus() {
        builderUnaryPlus()
    }

    @ElementBuilder
    context(builder: ChildrenBuilder)
    inline operator fun <P : Props> ElementType<P>.invoke() {
        builderInvoke()
    }

    @ElementBuilder
    @Suppress("INVISIBLE_REFERENCE")
    @kotlin.internal.LowPriorityInOverloadResolution
    context(builder: ChildrenBuilder)
    inline operator fun <P : Props> ElementType<P>.invoke(
        noinline block: P.() -> Unit,
    ) {
        builderInvoke(block)
    }

    @ElementBuilder
    context(builder: ChildrenBuilder)
    inline operator fun <P : PropsWithChildren> ElementType<P>.invoke(
        noinline block: context(ChildrenBuilder) P.() -> Unit,
    ) {
        builderInvoke(block)
    }

    @ElementBuilder
    context(builder: ChildrenBuilder)
    inline operator fun <T> Provider<T>.invoke(
        value: T,
        noinline block: context(ChildrenBuilder) () -> Unit,
    ) {
        builderInvoke(value, block)
    }
}
