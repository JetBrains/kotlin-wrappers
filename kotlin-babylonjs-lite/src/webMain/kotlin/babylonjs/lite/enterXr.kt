// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Enter an immersive WebGPU XR session that renders `scene` stereoscopically.
 *
 * Requires the **draft** WebXR/WebGPU binding (`XRGPUBinding`), which no browser
 * implements yet — call {@link isXrSessionSupported} first and gate your UI on it.
 * The engine's adapter **must** be XR-compatible — call {@link enableXrCompatibleAdapter}
 * before `createDevice` (or `createEngine` when it creates its own device); otherwise the binding throws and this rejects.
 * The normal canvas render loop is stopped for the session's duration and resumed
 * when it ends.
 *
 * @param scene - A registered scene (call `registerScene` before entering).
 * @param options - Session configuration; see {@link XrSessionOptions}.
 * @returns The active {@link XrSessionContext}.
 * @throws If WebXR or the WebGPU binding is unavailable, or the session request fails.
 */

external fun enterXr(
    scene: SceneContext,
    options: XrSessionOptions? = definedExternally,
): js.promise.Promise<XrSessionContext>
