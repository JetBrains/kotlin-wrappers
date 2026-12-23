// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Bind a texture to one of the effect's texture slots, marking the bind group dirty so it is rebuilt.
 * @param wrapper - The effect wrapper to update.
 * @param bindingNameOrIndex - The texture binding's name or numeric index.
 * @param texture - The texture to bind.
 */

external fun setEffectTexture(
    wrapper: EffectWrapper,
    bindingNameOrIndex: JsAny, /* string | number */
    texture: Texture2D,
)
