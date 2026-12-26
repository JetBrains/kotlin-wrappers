// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Depth participation. `"none"` uses `SpriteRenderer`; depth-enabled modes use `addToScene`. */

@JsUnion
sealed /* union */
external interface Sprite2DDepthMode

inline val Sprite2DDepthMode.Companion.none: Sprite2DDepthMode
    get() = unsafeCast("none")

inline val Sprite2DDepthMode.Companion.test: Sprite2DDepthMode
    get() = unsafeCast("test")

inline val Sprite2DDepthMode.Companion.testWrite: Sprite2DDepthMode
    get() = unsafeCast("test-write")

