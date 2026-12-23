// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Evaluate one skinned mesh into a CPU VAT payload without allocating or uploading a GPU texture. */

external fun prepareVat(
    mesh: Mesh,
    groups: js.array.ReadonlyArray<AnimationGroup>,
    opts: VatBakeOptions? = definedExternally,
): PreparedVatBakeResult
