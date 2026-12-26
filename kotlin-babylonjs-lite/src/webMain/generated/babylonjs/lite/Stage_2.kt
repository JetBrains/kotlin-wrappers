// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Which shader stage an emitter writes into. Neutral blocks can run in either;
 *  the walker places them in the stage of their consumer (fragment by default). */

@JsUnion
sealed /* union */
external interface Stage_2

inline val Stage_2.Companion.vertex: Stage_2
    get() = unsafeCast("vertex")

inline val Stage_2.Companion.fragment: Stage_2
    get() = unsafeCast("fragment")

