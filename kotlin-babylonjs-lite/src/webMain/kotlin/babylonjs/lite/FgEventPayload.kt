// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Payload carried by a pumped event. `tick` carries `{ deltaMs, deltaTime }`;
 *  `customEvent` carries `{ eventName, values }`. */

external interface FgEventPayload {
    operator fun get(key: String): JsAny?
    operator fun set(key: String, value: JsAny?)
}
