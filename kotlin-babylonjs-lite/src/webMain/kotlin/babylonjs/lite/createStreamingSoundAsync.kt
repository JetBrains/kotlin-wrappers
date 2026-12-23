// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a streaming, media-element-backed sound routed to the given output bus
 * (or the engine's default main bus). Requires a real-time `AudioContext`.
 * @param engine - The audio engine.
 * @param source - A URL, a list of candidate URLs, or an `HTMLMediaElement`.
 * @param options - Streaming sound options.
 * @returns A promise that resolves with the ready sound.
 */

external fun createStreamingSoundAsync(
    engine: AudioEngine,
    source: StreamingSoundSource,
    options: StreamingSoundOptions? = definedExternally,
): js.promise.Promise<StreamingSound>
