// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** WGSL scalar/vector/matrix types supported for ShaderMaterial uniforms. */

@JsUnion
sealed /* union */
external interface ShaderUniformType

inline val ShaderUniformType.Companion.f32: ShaderUniformType
    get() = unsafeCast("f32")

inline val ShaderUniformType.Companion.u32: ShaderUniformType
    get() = unsafeCast("u32")

inline val ShaderUniformType.Companion.i32: ShaderUniformType
    get() = unsafeCast("i32")

inline val ShaderUniformType.Companion.vec2F32: ShaderUniformType
    get() = unsafeCast("vec2<f32>")

inline val ShaderUniformType.Companion.vec3F32: ShaderUniformType
    get() = unsafeCast("vec3<f32>")

inline val ShaderUniformType.Companion.vec4F32: ShaderUniformType
    get() = unsafeCast("vec4<f32>")

inline val ShaderUniformType.Companion.mat4x4F32: ShaderUniformType
    get() = unsafeCast("mat4x4<f32>")

