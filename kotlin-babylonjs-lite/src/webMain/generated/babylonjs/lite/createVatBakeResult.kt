// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Upload an offline-prepared VAT payload and reconstruct the result consumed by {@link attachVat}.
 *  This performs no animation evaluation; callers are responsible for persisting and invalidating their
 *  prepared bytes when source animation data or their bake recipe changes. */

external fun createVatBakeResult(engine: EngineContext, prepared: PreparedVatBakeResult): VatBakeResult
