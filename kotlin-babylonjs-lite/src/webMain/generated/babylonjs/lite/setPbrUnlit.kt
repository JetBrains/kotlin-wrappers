// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Make `mat` unlit: the base color is output directly, bypassing all lighting, IBL,
 *  and tonemap (matches `KHR_materials_unlit`). Optional `unlitColor` is a linear-RGB tint
 *  applied to the base color. Registers the unlit extension globally (idempotent). Call
 *  before the scene is first built. */

external fun setPbrUnlit(
    mat: PbrMaterialPropsPartial_54,
    unlitColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)? = definedExternally,
)
