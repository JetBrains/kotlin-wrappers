// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates and mounts the unmute button. It is shown while the engine's context
 * is not `"running"` and hidden once it resumes; clicking it unlocks the engine.
 * @param engine - The audio engine to unlock.
 * @param options - UI options (parent element).
 * @returns The UI handle; dispose it with {@link disposeUnmuteUI}.
 */

external fun createUnmuteUI(engine: AudioEngine, options: UnmuteUIOptions? = definedExternally): UnmuteUI
