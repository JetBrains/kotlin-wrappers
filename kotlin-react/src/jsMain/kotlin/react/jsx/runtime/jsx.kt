package react.jsx.runtime

import js.objects.unsafeJso
import react.ElementType
import react.Props
import react.ReactElement
import react.jsx.runtime.raw.jsxRaw
import react.jsx.runtime.raw.jsxsRaw

@PublishedApi
internal fun <P : Props> jsx(
    type: ElementType<P>,
): ReactElement<P> =
    jsxRaw(
        type = type,
        props = unsafeJso(),
    )

internal fun <P : Props> jsx(
    type: ElementType<P>,
    data: ElementData<P>,
): ReactElement<P> {
    val create = if (data.jsxMode) jsxRaw else jsxsRaw

    return create(
        type = type,
        props = data.props,
        key = data.key,
    )
}
