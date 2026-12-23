// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Loads and decodes audio into a reusable {@link SoundBuffer}.
 * @param engine - The audio engine.
 * @param source - An `AudioBuffer`, `ArrayBuffer`, URL, or URL list.
 * @param options - Decode options.
 * @returns A promise that resolves with the decoded buffer.
 */

external fun createSoundBufferAsync(
    engine: AudioEngine,
    source: SoundSource,
    options: SoundBufferOptions? = definedExternally,
): js.promise.Promise<SoundBuffer>
