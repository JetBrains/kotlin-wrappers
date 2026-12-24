package react

import react.jsx.runtime.ElementData
import react.jsx.runtime.jsx

inline fun <P : Props> ElementType<P>.create(): ReactElement<P> =
    jsx(this)

fun <P : Props> ElementType<P>.create(
    block: P.() -> Unit,
): ReactElement<P> =
    jsx(
        type = this,
        data = ElementData(null, block),
    )
