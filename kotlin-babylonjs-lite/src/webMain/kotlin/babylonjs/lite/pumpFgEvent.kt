// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Dispatch `payload` to every handler subscribed to `channel`. Iterates a
 *  snapshot so a handler may safely (un)subscribe during dispatch. */

external fun pumpFgEvent(bus: FgEventBus, channel: String, payload: FgEventPayload)
