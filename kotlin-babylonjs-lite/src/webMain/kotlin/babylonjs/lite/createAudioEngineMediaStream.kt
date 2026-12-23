// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Mirrors an engine's final master output into a MediaStream.
 *
 * Real-time Web Audio is required because OfflineAudioContext has no
 * MediaStream destination. The engine's audible destination remains connected.
 */

external fun createAudioEngineMediaStream(engine: AudioEngine): AudioEngineMediaStream
