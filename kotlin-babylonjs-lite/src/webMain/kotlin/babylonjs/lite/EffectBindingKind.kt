// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Kind of GPU binding an effect exposes: a uniform buffer, a sampled texture, or a sampler. */

@JsUnion
sealed /* union */
external interface EffectBindingKind

inline val EffectBindingKind.Companion.uniform: EffectBindingKind
    get() = unsafeCast("uniform")

inline val EffectBindingKind.Companion.texture: EffectBindingKind
    get() = unsafeCast("texture")

inline val EffectBindingKind.Companion.sampler: EffectBindingKind
    get() = unsafeCast("sampler")

