// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Bake sibling skinned meshes together. Every requested frame is evaluated once, then each mesh's
 * matching skeleton binding is copied. Byte-identical payloads share one ref-counted GPU texture.
 */

external fun bakeVatMany(
    engine: EngineContext,
    targets: js.array.ReadonlyArray<VatBakeTarget>,
    groups: js.array.ReadonlyArray<AnimationGroup>,
): js.array.ReadonlyArray<VatBakeResult>
