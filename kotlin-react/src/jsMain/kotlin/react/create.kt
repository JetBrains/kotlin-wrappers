package react

import react.jsx.runtime.ElementData
import react.jsx.runtime.ElementDataWithBuilder
import react.jsx.runtime.jsx

inline fun <P : Props> ElementType<P>.create(): ReactElement<P> =
    jsx(this)

@Suppress("INVISIBLE_REFERENCE")
@kotlin.internal.LowPriorityInOverloadResolution
fun <P : Props> ElementType<P>.create(
    block: P.() -> Unit,
): ReactElement<P> =
    jsx(
        type = this,
        data = ElementData(null, block),
    )

fun <P : PropsWithChildren> ElementType<P>.create(
    block: context(ChildrenBuilder) P.() -> Unit,
): ReactElement<P> =
    jsx(
        type = this,
        data = ElementDataWithBuilder(null, block),
    )
