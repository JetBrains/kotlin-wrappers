// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/**
 * Full variant data for a loaded glTF asset.
 * Populated by loadGltf() when KHR_materials_variants is present.
 *
 * Note: variant data holds direct references to Mesh objects from the load.
 * Cloned hierarchies (via cloneTransformNode) are NOT variant-aware.
 */

@JsPlainObject
external interface MaterialVariantData {
    /** Ordered list of available variant names. */

    val names: js.array.ReadonlyArray<JsString>

    /** Per-variant mesh→material mappings. Key = variant name. */

    val variants: js.objects.Record<JsString, js.array.ReadonlyArray<VariantMeshEntry>>

    /** Original (default) materials for all variant-participating meshes. */

    val originals: js.array.ReadonlyArray<VariantMeshEntry>
}
