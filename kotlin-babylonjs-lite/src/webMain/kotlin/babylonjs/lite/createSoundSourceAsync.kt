// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Wraps an arbitrary Web Audio node as a sound source, routed to the given
 * output bus (or the engine's default main bus).
 * @param engine - The audio engine.
 * @param node - The input node to wrap (its output is routed through the graph).
 * @param options - Source options.
 * @returns A promise that resolves with the ready source.
 */

external fun createSoundSourceAsync(
    engine: AudioEngine,
    node: web.audio.AudioNode,
    options: SoundSourceOptions? = definedExternally,
): js.promise.Promise<AudioInputSource>
