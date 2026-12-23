// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** Logical vertex-input layout for a ShaderMaterial pipeline. */

@JsUnion
sealed /* union */
external interface ShaderMaterialPipelineLayout

inline val ShaderMaterialPipelineLayout.Companion.mesh: ShaderMaterialPipelineLayout
    get() = unsafeCast("mesh")

inline val ShaderMaterialPipelineLayout.Companion.thinInstances: ShaderMaterialPipelineLayout
    get() = unsafeCast("thin-instances")

inline val ShaderMaterialPipelineLayout.Companion.thinInstancesColor: ShaderMaterialPipelineLayout
    get() = unsafeCast("thin-instances-color")

