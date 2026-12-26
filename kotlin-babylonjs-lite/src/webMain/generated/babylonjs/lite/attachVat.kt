// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Attach a baked VAT to a mesh: builds the settings UBO, sets `mesh.vat` (reusing the skeleton's
 * joints/weights vertex buffers), and DROPS the live skeleton so it's no longer CPU-updated. Returns a
 * handle that advances the animation clock.
 *
 * @param engine - Engine context.
 * @param mesh   - The mesh that was baked (still has `mesh.skeleton`).
 * @param baked  - The result of `bakeVat`.
 * @param clip   - Initial clip name to play (defaults to the first baked clip).
 */

external fun attachVat(
    engine: EngineContext,
    mesh: Mesh,
    baked: VatBakeResult,
    clip: String? = definedExternally,
): VatHandle
