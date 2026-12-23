// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * Which eye a view renders. Structurally identical to the DOM `XREye` alias, but
 * declared locally so the public `.d.ts` rollup (api-extractor) never has to
 * follow an ambient `@types/webxr` type alias.
 */

@JsUnion
sealed /* union */
external interface XrEye

inline val XrEye.Companion.none: XrEye
    get() = unsafeCast("none")

inline val XrEye.Companion.left: XrEye
    get() = unsafeCast("left")

inline val XrEye.Companion.right: XrEye
    get() = unsafeCast("right")

