// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** BJS-compatible injection-point names accepted by {@link MaterialPlugin.getCustomCode}. */

@JsUnion
sealed /* union */
external interface MaterialPluginPoint

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_DEFINITIONS: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_DEFINITIONS")

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_MAIN_BEGIN: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_MAIN_BEGIN")

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_UPDATE_ALPHA: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_UPDATE_ALPHA")

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_UPDATE_DIFFUSE: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_UPDATE_DIFFUSE")

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_BEFORE_LIGHTS: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_BEFORE_LIGHTS")

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_BEFORE_FINALCOLORCOMPOSITION: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_BEFORE_FINALCOLORCOMPOSITION")

inline val MaterialPluginPoint.Companion.CUSTOM_FRAGMENT_BEFORE_FRAGCOLOR: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_FRAGMENT_BEFORE_FRAGCOLOR")

inline val MaterialPluginPoint.Companion.CUSTOM_VERTEX_MAIN_BEGIN: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_VERTEX_MAIN_BEGIN")

inline val MaterialPluginPoint.Companion.CUSTOM_VERTEX_UPDATE_WORLDPOS: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_VERTEX_UPDATE_WORLDPOS")

inline val MaterialPluginPoint.Companion.CUSTOM_VERTEX_MAIN_END: MaterialPluginPoint
    get() = unsafeCast("CUSTOM_VERTEX_MAIN_END")

