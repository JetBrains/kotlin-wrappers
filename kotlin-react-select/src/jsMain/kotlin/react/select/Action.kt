package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Action

inline val Action.Companion.selectOption: Action
    get() = unsafeCast("select-option")

inline val Action.Companion.deselectOption: Action
    get() = unsafeCast("deselect-option")

inline val Action.Companion.removeValue: Action
    get() = unsafeCast("remove-value")

inline val Action.Companion.popValue: Action
    get() = unsafeCast("pop-value")

inline val Action.Companion.clear: Action
    get() = unsafeCast("clear")

inline val Action.Companion.createOption: Action
    get() = unsafeCast("create-option")
