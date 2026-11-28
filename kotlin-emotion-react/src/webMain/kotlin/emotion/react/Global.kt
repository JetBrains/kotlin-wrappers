@file:JsModule("@emotion/react")

package emotion.react

import emotion.serialize.CSSObject
import react.FC
import react.Props
import web.cssom.Rules

external interface GlobalProps : Props {
    var styles: Rules<CSSObject>
}

external val Global: FC<GlobalProps>
