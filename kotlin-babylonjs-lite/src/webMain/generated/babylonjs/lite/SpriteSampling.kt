// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Texture sampling mode for a sprite atlas. */

@JsUnion
sealed /* union */
external interface SpriteSampling

inline val SpriteSampling.Companion.linear: SpriteSampling
    get() = unsafeCast("linear")

inline val SpriteSampling.Companion.nearest: SpriteSampling
    get() = unsafeCast("nearest")

