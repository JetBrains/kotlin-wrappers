package react.dom

import js.reflect.unsafeCast
import js.union.JsUnion

// Will be expanded to include all of https://github.com/tc39/proposal-import-attributes
@JsUnion
sealed /* union */
external interface PreinitModuleAs

inline val PreinitModuleAs.Companion.script: PreinitModuleAs
    get() = unsafeCast("script")
