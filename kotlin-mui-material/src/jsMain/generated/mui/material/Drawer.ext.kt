// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface DrawerVariant

inline val DrawerVariant.Companion.permanent: DrawerVariant
    get() = unsafeCast("permanent")

inline val DrawerVariant.Companion.persistent: DrawerVariant
    get() = unsafeCast("persistent")

inline val DrawerVariant.Companion.temporary: DrawerVariant
    get() = unsafeCast("temporary")

@JsUnion
sealed /* union */
external interface DrawerAnchor

inline val DrawerAnchor.Companion.left: DrawerAnchor
    get() = unsafeCast("left")

inline val DrawerAnchor.Companion.top: DrawerAnchor
    get() = unsafeCast("top")

inline val DrawerAnchor.Companion.right: DrawerAnchor
    get() = unsafeCast("right")

inline val DrawerAnchor.Companion.bottom: DrawerAnchor
    get() = unsafeCast("bottom")
