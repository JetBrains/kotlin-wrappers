package emotion.serialize

import csstype.Properties
import csstype.Rules

external interface CSSObject :
    Properties,
    Rules<CSSObject>
