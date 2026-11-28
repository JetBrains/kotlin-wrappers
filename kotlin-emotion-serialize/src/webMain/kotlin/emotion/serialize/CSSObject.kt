package emotion.serialize

import csstype.Properties
import web.cssom.Rules

external interface CSSObject :
    Properties,
    Rules<CSSObject>
