// Automatically generated - do not modify!

package tanstack.query.core

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface NotifyEventType

inline val NotifyEventType.Companion.added: NotifyEventType
    get() = unsafeCast("added")

inline val NotifyEventType.Companion.removed: NotifyEventType
    get() = unsafeCast("removed")

inline val NotifyEventType.Companion.updated: NotifyEventType
    get() = unsafeCast("updated")

inline val NotifyEventType.Companion.observerAdded: NotifyEventType
    get() = unsafeCast("observerAdded")

inline val NotifyEventType.Companion.observerRemoved: NotifyEventType
    get() = unsafeCast("observerRemoved")

inline val NotifyEventType.Companion.observerResultsUpdated: NotifyEventType
    get() = unsafeCast("observerResultsUpdated")

inline val NotifyEventType.Companion.observerOptionsUpdated: NotifyEventType
    get() = unsafeCast("observerOptionsUpdated")
