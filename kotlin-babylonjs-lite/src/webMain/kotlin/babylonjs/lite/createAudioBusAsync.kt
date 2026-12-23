// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a generic mixer bus routed to another bus (defaulting to the engine's
 * default main bus). Multiple sounds/buses can be routed through a bus to mix
 * and control their combined volume.
 * @param engine - The audio engine.
 * @param name - A name for the bus.
 * @param options - Bus options.
 * @returns A promise that resolves with the ready bus.
 */

external fun createAudioBusAsync(
    engine: AudioEngine,
    name: String,
    options: AudioBusOptions? = definedExternally,
): js.promise.Promise<AudioBus>
