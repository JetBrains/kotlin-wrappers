// Automatically generated - do not modify!

package mui.material

import js.reflect.unsafeCast
import js.union.JsUnion
import react.dom.html.TdAlign
import react.dom.html.TdHTMLAttributes
import web.html.HTMLTableCellElement

typealias TableCellBaseProps = TdHTMLAttributes<HTMLTableCellElement>

@JsUnion
sealed /* union */
external interface SortDirection

inline val SortDirection.Companion.asc: SortDirection
    get() = unsafeCast("asc")

inline val SortDirection.Companion.desc: SortDirection
    get() = unsafeCast("desc")

inline val SortDirection.Companion.`false`: SortDirection
    get() = unsafeCast(false)

@JsUnion
sealed /* union */
external interface TableCellVariant

inline val TableCellVariant.Companion.head: TableCellVariant
    get() = unsafeCast("head")

inline val TableCellVariant.Companion.body: TableCellVariant
    get() = unsafeCast("body")

inline val TableCellVariant.Companion.footer: TableCellVariant
    get() = unsafeCast("footer")

typealias TableCellAlign = TdAlign /* 'inherit' | 'left' | 'center' | 'right' | 'justify' */

@JsUnion
sealed /* union */
external interface TableCellPadding

inline val TableCellPadding.Companion.normal: TableCellPadding
    get() = unsafeCast("normal")

inline val TableCellPadding.Companion.checkbox: TableCellPadding
    get() = unsafeCast("checkbox")

inline val TableCellPadding.Companion.none: TableCellPadding
    get() = unsafeCast("none")
