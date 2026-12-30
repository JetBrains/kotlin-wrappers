// Automatically generated - do not modify!

package mui.base

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface AutocompleteHighlightChangeReason

inline val AutocompleteHighlightChangeReason.Companion.keyboard: AutocompleteHighlightChangeReason
    get() = unsafeCast("keyboard")

inline val AutocompleteHighlightChangeReason.Companion.mouse: AutocompleteHighlightChangeReason
    get() = unsafeCast("mouse")

inline val AutocompleteHighlightChangeReason.Companion.auto: AutocompleteHighlightChangeReason
    get() = unsafeCast("auto")

inline val AutocompleteHighlightChangeReason.Companion.touch: AutocompleteHighlightChangeReason
    get() = unsafeCast("touch")

@JsUnion
sealed /* union */
external interface AutocompleteChangeReason

inline val AutocompleteChangeReason.Companion.createOption: AutocompleteChangeReason
    get() = unsafeCast("createOption")

inline val AutocompleteChangeReason.Companion.selectOption: AutocompleteChangeReason
    get() = unsafeCast("selectOption")

inline val AutocompleteChangeReason.Companion.removeOption: AutocompleteChangeReason
    get() = unsafeCast("removeOption")

inline val AutocompleteChangeReason.Companion.clear: AutocompleteChangeReason
    get() = unsafeCast("clear")

inline val AutocompleteChangeReason.Companion.blur: AutocompleteChangeReason
    get() = unsafeCast("blur")

@JsUnion
sealed /* union */
external interface AutocompleteCloseReason

inline val AutocompleteCloseReason.Companion.createOption: AutocompleteCloseReason
    get() = unsafeCast("createOption")

inline val AutocompleteCloseReason.Companion.toggleInput: AutocompleteCloseReason
    get() = unsafeCast("toggleInput")

inline val AutocompleteCloseReason.Companion.escape: AutocompleteCloseReason
    get() = unsafeCast("escape")

inline val AutocompleteCloseReason.Companion.selectOption: AutocompleteCloseReason
    get() = unsafeCast("selectOption")

inline val AutocompleteCloseReason.Companion.removeOption: AutocompleteCloseReason
    get() = unsafeCast("removeOption")

inline val AutocompleteCloseReason.Companion.blur: AutocompleteCloseReason
    get() = unsafeCast("blur")

@JsUnion
sealed /* union */
external interface AutocompleteInputChangeReason

inline val AutocompleteInputChangeReason.Companion.input: AutocompleteInputChangeReason
    get() = unsafeCast("input")

inline val AutocompleteInputChangeReason.Companion.reset: AutocompleteInputChangeReason
    get() = unsafeCast("reset")

inline val AutocompleteInputChangeReason.Companion.clear: AutocompleteInputChangeReason
    get() = unsafeCast("clear")

inline val AutocompleteInputChangeReason.Companion.blur: AutocompleteInputChangeReason
    get() = unsafeCast("blur")

inline val AutocompleteInputChangeReason.Companion.selectOption: AutocompleteInputChangeReason
    get() = unsafeCast("selectOption")

inline val AutocompleteInputChangeReason.Companion.removeOption: AutocompleteInputChangeReason
    get() = unsafeCast("removeOption")

@JsUnion
sealed /* union */
external interface MatchFrom

inline val MatchFrom.Companion.any: MatchFrom
    get() = unsafeCast("any")

inline val MatchFrom.Companion.start: MatchFrom
    get() = unsafeCast("start")

@JsUnion
sealed /* union */
external interface BlurOnSelect

inline val BlurOnSelect.Companion.touch: BlurOnSelect
    get() = unsafeCast("touch")

inline val BlurOnSelect.Companion.mouse: BlurOnSelect
    get() = unsafeCast("mouse")

inline val BlurOnSelect.Companion.`true`: BlurOnSelect
    get() = unsafeCast(true)

inline val BlurOnSelect.Companion.`false`: BlurOnSelect
    get() = unsafeCast(false)
