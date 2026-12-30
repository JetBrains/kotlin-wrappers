// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion
import react.dom.html.LabelHTMLAttributes
import web.html.HTMLLabelElement

typealias FormLabelBaseProps = LabelHTMLAttributes<HTMLLabelElement>

@JsUnion
sealed /* union */
external interface FormLabelColor

inline val FormLabelColor.Companion.primary: FormLabelColor
    get() = unsafeCast("primary")

inline val FormLabelColor.Companion.secondary: FormLabelColor
    get() = unsafeCast("secondary")

inline val FormLabelColor.Companion.error: FormLabelColor
    get() = unsafeCast("error")

inline val FormLabelColor.Companion.info: FormLabelColor
    get() = unsafeCast("info")

inline val FormLabelColor.Companion.success: FormLabelColor
    get() = unsafeCast("success")

inline val FormLabelColor.Companion.warning: FormLabelColor
    get() = unsafeCast("warning")
