// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Run a synchronous callback inside validation, out-of-memory and internal error scopes on the engine's
 * current device and report what its GPU commands raised. Allocation and validation failures surface
 * asynchronously in WebGPU, so this is how a caller detects that resources it just created are unusable.
 * Captured errors are not delivered to {@link onEngineGpuError}. Work that the callback leaves pending
 * after it returns is not captured, so a callback returning a promise is rejected. If the callback throws,
 * the scopes are closed and the exception propagates.
 */

external fun <T : JsAny?> captureEngineGpuErrors(
    engine: EngineContext,
    callback: () -> T,
): js.promise.Promise<EngineGpuErrorCapture<T>>
