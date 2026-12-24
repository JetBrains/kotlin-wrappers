package emotion.serialize

import kotlinx.js.JsPlainObject
import web.cssom.Rules

@JsPlainObject
external interface CSSObject :
    CSSProperties,
    Rules<CSSObject>
