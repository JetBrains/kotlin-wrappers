// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Sets the material a mesh's shadow is cast through, instead of a depth-only view of `material` itself.
 *
 * Honoured by every caster path: PCF, CSM (including the static cache) and ESM build the caster's depth view from
 * `casterMaterial` and re-evaluate the caster set when either material is rebuilt or re-pointed.
 * The override material does not need to be assigned to any mesh or added to a scene.
 *
 * @param material - The material assigned to the mesh (the one that renders in the main pass).
 * @param casterMaterial - Material to cast this mesh's shadow through, or `null` to cast through `material`.
 */

external fun setShadowCasterMaterial(material: Material, casterMaterial: Material?)
