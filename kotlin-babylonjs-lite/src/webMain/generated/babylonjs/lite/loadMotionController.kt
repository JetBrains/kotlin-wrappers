// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Resolve, fetch, and load the real motion-controller model for an input source.
 * Returns `null` (never throws) if the source advertises no known profile or any
 * network/parse step fails, so callers can keep a placeholder visual. The returned
 * container is **not** yet added to a scene — the caller owns `addToScene`.
 */

external fun loadMotionController(
    engine: EngineContext,
    source: web.xr.XRInputSource,
    handedness: XrHandedness,
    options: XrMotionControllerProfileOptions? = definedExternally,
): js.promise.Promise<MotionController>
