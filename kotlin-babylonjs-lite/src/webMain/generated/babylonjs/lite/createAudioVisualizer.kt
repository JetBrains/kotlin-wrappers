// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Creates a real-time visualizer that taps the host's analyzer and draws to the
 * given canvas. Enables the analyzer on the host if it is not already enabled.
 * Call {@link startAudioVisualizer} to begin the animation loop.
 * @param host - A `StaticSound`, `StreamingSound`, `AudioBus`, or input source.
 * @param canvas - The destination 2D canvas.
 * @param options - Visualizer options.
 * @returns The visualizer handle; dispose it with {@link disposeAudioVisualizer}.
 * @throws If a 2D context cannot be obtained from the canvas.
 */

external fun createAudioVisualizer(
    host: AudioGraphHost,
    canvas: web.html.HTMLCanvasElement,
    options: AudioVisualizerOptions? = definedExternally,
): AudioVisualizer
