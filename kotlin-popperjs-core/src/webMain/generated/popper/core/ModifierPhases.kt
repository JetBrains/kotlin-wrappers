// Automatically generated - do not modify!

package popper.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface ModifierPhases

inline val ModifierPhases.Companion.beforeRead: ModifierPhases
    get() = unsafeCast("beforeRead")

inline val ModifierPhases.Companion.read: ModifierPhases
    get() = unsafeCast("read")

inline val ModifierPhases.Companion.afterRead: ModifierPhases
    get() = unsafeCast("afterRead")

inline val ModifierPhases.Companion.beforeMain: ModifierPhases
    get() = unsafeCast("beforeMain")

inline val ModifierPhases.Companion.main: ModifierPhases
    get() = unsafeCast("main")

inline val ModifierPhases.Companion.afterMain: ModifierPhases
    get() = unsafeCast("afterMain")

inline val ModifierPhases.Companion.beforeWrite: ModifierPhases
    get() = unsafeCast("beforeWrite")

inline val ModifierPhases.Companion.write: ModifierPhases
    get() = unsafeCast("write")

inline val ModifierPhases.Companion.afterWrite: ModifierPhases
    get() = unsafeCast("afterWrite")
