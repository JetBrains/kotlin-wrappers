// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Write data into the effect's uniform buffer(s). Pass a single buffer to write the
 * wrapper's only uniform slot, or a record keyed by binding name/index to write specific slots.
 * @param wrapper - The effect wrapper to update.
 * @param data - The uniform bytes, or a map of binding key to uniform bytes.
 */

external fun setEffectUniforms(
    wrapper: EffectWrapper,
    `data`: JsAny, /* ArrayBuffer | ArrayBufferView | Record<string | number, ArrayBuffer | ArrayBufferView> */
)
