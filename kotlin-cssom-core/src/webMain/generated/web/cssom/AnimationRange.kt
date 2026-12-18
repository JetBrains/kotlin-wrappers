// Automatically generated - do not modify!

package web.cssom

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface AnimationRange

inline val AnimationRange.Companion.contain: AnimationRange
    get() = unsafeCast("contain")

inline val AnimationRange.Companion.cover: AnimationRange
    get() = unsafeCast("cover")

inline val AnimationRange.Companion.entry: AnimationRange
    get() = unsafeCast("entry")

inline val AnimationRange.Companion.entryCrossing: AnimationRange
    get() = unsafeCast("entry-crossing")

inline val AnimationRange.Companion.exit: AnimationRange
    get() = unsafeCast("exit")

inline val AnimationRange.Companion.exitCrossing: AnimationRange
    get() = unsafeCast("exit-crossing")
