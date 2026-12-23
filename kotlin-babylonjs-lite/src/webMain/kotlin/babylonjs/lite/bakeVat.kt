// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Bake the given animation clips of a skinned mesh into a VAT texture. The clips are laid out as
 * contiguous row blocks (clip 0 first), one texture row per frame. The mesh must still have its live
 * `skeleton` at bake time (the bone matrices are read from it as each frame is evaluated).
 *
 * @param engine - Engine context.
 * @param mesh   - The skinned source mesh (must have `mesh.skeleton`).
 * @param groups - The animation clips to bake (e.g. a creature's gait clips).
 * @param opts   - Optional extras to capture during the bake (e.g. per-frame bone origins).
 */

external fun bakeVat(
    engine: EngineContext,
    mesh: Mesh,
    groups: js.array.ReadonlyArray<AnimationGroup>,
    opts: VatBakeOptions? = definedExternally,
): VatBakeResult
