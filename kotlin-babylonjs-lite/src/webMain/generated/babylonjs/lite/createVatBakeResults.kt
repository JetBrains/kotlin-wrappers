// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Upload a batch of offline-prepared VAT payloads. Byte-identical sibling payloads share one texture,
 *  matching {@link bakeVatMany}. */

external fun createVatBakeResults(
    engine: EngineContext,
    prepared: js.array.ReadonlyArray<PreparedVatBakeResult>,
): js.array.ReadonlyArray<VatBakeResult>
