// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

/** What to draw in the visualizer. */

@JsUnion
sealed /* union */
external interface AudioVisualizerMode

inline val AudioVisualizerMode.Companion.bars: AudioVisualizerMode
    get() = unsafeCast("bars")

inline val AudioVisualizerMode.Companion.waveform: AudioVisualizerMode
    get() = unsafeCast("waveform")

inline val AudioVisualizerMode.Companion.both: AudioVisualizerMode
    get() = unsafeCast("both")

