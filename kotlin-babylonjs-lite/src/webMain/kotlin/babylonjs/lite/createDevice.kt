// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Acquire a GPU device without a canvas or engine, e.g. while the rest of the app downloads.
 *  A successful `createEngine` call takes ownership and destroys it on engine disposal.
 *  Use `disposeDevice` if no engine takes ownership. */

external fun createDevice(options: DeviceOptions? = definedExternally): js.promise.Promise<DeviceContext>
