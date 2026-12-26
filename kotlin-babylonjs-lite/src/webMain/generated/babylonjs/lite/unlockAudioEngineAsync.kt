// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Unlocks (resumes) the audio engine. Browsers require a user gesture before a
 * real-time context can produce sound; call this from a click/tap handler.
 * @param engine - The audio engine.
 */

external fun unlockAudioEngineAsync(engine: AudioEngine): js.promise.Promise<js.void.Void>
