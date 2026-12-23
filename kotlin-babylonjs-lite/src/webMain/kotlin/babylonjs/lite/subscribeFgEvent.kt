// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Subscribe `handler` to a channel. Returns an unsubscribe function.
 *  Handlers fire in subscription order — callers control ordering by the order
 *  in which they subscribe (see runtime init-priority). */

external fun subscribeFgEvent(
    bus: FgEventBus,
    channel: String,
    handler: FgEventHandler,
    owner: (JsAny /* object */)? = definedExternally,
): () -> Unit
