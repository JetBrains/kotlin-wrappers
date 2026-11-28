@file:JsModule("@emotion/react")

package emotion.react

import csstype.Rules
import emotion.serialize.CSSObject
import react.FC
import react.Props

external interface GlobalProps : Props {
    var styles: Rules<CSSObject>
}

external val Global: FC<GlobalProps>
