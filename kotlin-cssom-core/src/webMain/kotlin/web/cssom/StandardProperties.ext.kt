package web.cssom

import js.objects.Object
import js.reflect.unsafeCast

@PublishedApi
internal external interface InternalPropertyMap {
    operator fun <T : JsAny> get(
        name: PropertyName<T>,
    ): T?

    operator fun <T : JsAny> set(
        name: PropertyName<T>,
        value: T?,
    )
}

inline operator fun <T : JsAny> StandardProperties.get(
    name: PropertyName<T>,
): T? =
    unsafeCast<InternalPropertyMap>(this)[name]

inline operator fun <T : JsAny> StandardProperties.set(
    name: PropertyName<T>,
    value: T?,
) {
    unsafeCast<InternalPropertyMap>(this)[name] = value
}

context(properties: StandardProperties)
inline operator fun StandardProperties?.unaryPlus() {
    Object.assign(properties, this)
}
