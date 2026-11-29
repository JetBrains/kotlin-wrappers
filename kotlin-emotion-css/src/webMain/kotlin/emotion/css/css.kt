@file:JsModule("@emotion/css")

package emotion.css

import emotion.serialize.CSSProperties
import web.cssom.ClassName

external fun css(
    properties: CSSProperties,
): ClassName
