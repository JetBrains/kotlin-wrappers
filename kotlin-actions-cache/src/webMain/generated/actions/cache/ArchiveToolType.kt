// Automatically generated - do not modify!

package actions.cache

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ArchiveToolType

inline val ArchiveToolType.Companion.GNU: ArchiveToolType
    get() = unsafeCast("gnu")

inline val ArchiveToolType.Companion.BSD: ArchiveToolType
    get() = unsafeCast("bsd")
