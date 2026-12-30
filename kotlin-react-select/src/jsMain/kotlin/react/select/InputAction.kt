package react.select

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface InputAction

inline val InputAction.Companion.setValue: InputAction
    get() = unsafeCast("set-value")

inline val InputAction.Companion.inputChange: InputAction
    get() = unsafeCast("input-change")

inline val InputAction.Companion.inputBlur: InputAction
    get() = unsafeCast("input-blur")

inline val InputAction.Companion.menuClose: InputAction
    get() = unsafeCast("menu-close")
