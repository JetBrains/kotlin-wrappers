// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a buffer-backed sound, routed to the given output bus (or the
 * engine's default main bus).
 * @param engine - The audio engine.
 * @param source - An `AudioBuffer`, `ArrayBuffer`, URL, URL list, or `SoundBuffer`.
 * @param options - Sound options.
 * @returns A promise that resolves with the ready sound.
 */

external fun createSoundAsync(
    engine: AudioEngine,
    source: SoundSource,
    options: StaticSoundOptions? = definedExternally,
): js.promise.Promise<StaticSound>
