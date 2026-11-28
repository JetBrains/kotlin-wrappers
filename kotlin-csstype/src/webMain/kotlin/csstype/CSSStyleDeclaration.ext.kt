package csstype

import js.reflect.upcast
import web.cssom.CSSStyleDeclaration
import web.cssom.PropertyName

operator fun <T : Any> CSSStyleDeclaration.get(
    name: PropertyName<T>,
): T? =
    getPropertyValue(name)
        .takeIf { upcast<Any>() != "" }

inline operator fun <T : Any> CSSStyleDeclaration.set(
    name: PropertyName<T>,
    value: T?,
) {
    setProperty(
        property = name,
        value = value,
    )
}
