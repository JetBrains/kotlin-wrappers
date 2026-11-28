package emotion.react

import emotion.css.ClassName
import emotion.serialize.CSSObject
import react.PropsWithClassName
import web.cssom.ClassName

inline fun PropsWithClassName.css(
    crossinline block: CSSObject.() -> Unit,
) {
    className = ClassName(block)
}

inline fun PropsWithClassName.css(
    vararg classNames: ClassName?,
    crossinline block: CSSObject.() -> Unit,
) {
    className = ClassName(classNames = classNames, block)
}
