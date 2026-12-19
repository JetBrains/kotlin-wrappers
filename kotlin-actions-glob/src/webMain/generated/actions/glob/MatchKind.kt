// Automatically generated - do not modify!

package actions.glob

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface MatchKind

/** Not matched */
inline val MatchKind.Companion.None: MatchKind
    get() = unsafeCast(0)

/** Matched if the path is a directory */
inline val MatchKind.Companion.Directory: MatchKind
    get() = unsafeCast(1)

/** Matched if the path is a regular file */
inline val MatchKind.Companion.File: MatchKind
    get() = unsafeCast(2)

/** Matched */
inline val MatchKind.Companion.All: MatchKind
    get() = unsafeCast(3)
