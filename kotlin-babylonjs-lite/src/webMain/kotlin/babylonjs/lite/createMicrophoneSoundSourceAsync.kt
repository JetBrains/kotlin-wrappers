// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Requests microphone access and wraps the resulting stream as a sound source.
 * The source does not auto-connect to the main bus by default (to avoid
 * feedback); attach an analyzer or set an `outBus` to use it.
 * @param engine - The audio engine.
 * @param options - Source options.
 * @returns A promise that resolves with the ready microphone source.
 * @throws If microphone access is denied or unavailable.
 */

external fun createMicrophoneSoundSourceAsync(
    engine: AudioEngine,
    options: SoundSourceOptions? = definedExternally,
): js.promise.Promise<AudioInputSource>
