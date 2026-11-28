package emotion.css

import emotion.serialize.CSSObject
import js.objects.unsafeJso
import web.cssom.ClassName

inline fun ClassName(
    crossinline block: CSSObject.() -> Unit,
): ClassName =
    css(unsafeJso(block))

inline fun ClassName(
    vararg classNames: ClassName?,
    crossinline block: CSSObject.() -> Unit,
): ClassName =
    cx(classNames = classNames + ClassName(block))
