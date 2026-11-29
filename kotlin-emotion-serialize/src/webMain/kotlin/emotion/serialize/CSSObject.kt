package emotion.serialize

import web.cssom.Rules

external interface CSSObject :
    CSSProperties,
    Rules<CSSObject>
