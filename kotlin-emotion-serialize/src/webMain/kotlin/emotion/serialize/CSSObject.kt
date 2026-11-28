package emotion.serialize

import csstype.Properties
import csstype.RuleBuilder

external interface CSSObject :
    Properties,
    RuleBuilder<CSSObject>
