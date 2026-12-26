// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for {@link createSoundSourceAsync} and {@link createMicrophoneSoundSourceAsync}. */

@JsPlainObject
external interface SoundSourceOptions {
    /** Optional name. */

    var name: String?

    /** Output bus. Defaults to the engine's main bus unless {@link outBusAutoDefault} is `false`. */

    var outBus: PrimaryAudioBus?

    /**
     * Whether the output bus defaults to the engine's main bus when {@link outBus}
     * is not set. Defaults to `true` for {@link createSoundSourceAsync} and `false`
     * for {@link createMicrophoneSoundSourceAsync} (a mic is usually analyzed, not
     * played back, to avoid feedback).
     */

    var outBusAutoDefault: Boolean?

    /** Initial volume. Defaults to `1`. */

    var volume: Double?
}
