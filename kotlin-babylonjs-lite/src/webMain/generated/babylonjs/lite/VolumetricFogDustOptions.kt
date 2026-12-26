// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createVolumetricFogDustTask`; every option is also an editable task field. */

@JsPlainObject
external interface VolumetricFogDustOptions {
    /** Task name. Default `"volumetric-fog-dust"`. */

    var name: String?

    /** Number of motes, an integer in [0, 16777216]. Default 16384. */

    var count: Double?

    /** Half-extent of the camera-centred box the motes wrap around in, metres. Default 8. */

    var radius: Double?

    /** Mean mote diameter, metres; each mote varies between half and one and a half times it. Default 0.003. */

    var size: Double?

    /** Mote radiance relative to the light the fog scatters toward the camera per unit extinction at the mote: 1 scatters
     *  like the medium itself. Default 8: dust grains scatter far more strongly forward than fine haze. */

    var intensity: Double?

    /** Mean drift velocity, metres per second. Default [0.008, 0.004, 0.004]. */

    var drift: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Amplitude of each mote's wandering, metres. Default 0.05. */

    var turbulence: Double?

    /** Share of each mote's light concentrated into short flashes, in [0, 1]; the mean brightness is unchanged.
     *  0 is a steady glow; 1 makes motes flash, up to about 7 times their mean, 0.5 to 2 times a second. Default 0.6. */

    var twinkle: Double?

    /** Multiplier applied to elapsed time. Default 1. */

    var timeScale: Double?
}
