@file:JsModule("@emotion/styled")

package emotion.styled

import emotion.serialize.CSSObject
import react.ElementType
import react.Props

@JsName("default")
external fun <P : Props> styled(
    type: ElementType<P>,
    options: StyledOptions? = definedExternally,
): ((P) -> CSSObject) -> StyledComponent<P>
