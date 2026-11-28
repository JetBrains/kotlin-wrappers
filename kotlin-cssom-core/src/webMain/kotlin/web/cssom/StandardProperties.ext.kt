package web.cssom

import js.objects.Object

context(properties: StandardProperties)
inline operator fun StandardProperties?.unaryPlus() {
    Object.assign(properties, this)
}
