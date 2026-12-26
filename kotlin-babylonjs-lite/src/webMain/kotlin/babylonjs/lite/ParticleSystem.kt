// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Pure-state data-oriented particle system. Behaviour is provided by the standalone functions below. */

@JsPlainObject
external interface ParticleSystem {
    /** Name of the NPE SystemBlock this system was built from, if any. */

    var name: String?
    val buffer: ParticleBuffer

    /** Particles emitted per simulated time unit. */

    var emitRate: Double

    /** Simulation advance per frame, before the per-step ratio. */

    var updateSpeed: Double

    /** When non-zero, the system stops once `_actualFrame` reaches this value. */

    var targetStopDuration: Double

    /** Rendering blend mode (Babylon.js BaseParticleSystem blend constants). */

    var blendMode: Double

    /** Particle texture, bound after the build's async loads settle (null until then / for headless builds). */

    var texture: Texture2D?

    /** Creation slots, run in Babylon.js fixed order on every spawned particle (null slots skipped). */

    var createLifeTime: ParticleStep?
    var createPosition: ParticleStep?
    var createDirection: ParticleStep?
    var createEmitPower: ParticleStep?
    var createSize: ParticleStep?
    var createAngle: ParticleStep?
    var createColor: ParticleStep?
    var createColorDead: ParticleStep?

    /** Update steps, run in graph order on every live particle each frame. */

    var updateSteps: js.array.ReadonlyArray<js.function.JsFunction<js.array.Tuple1<JsNumber>, js.void.Void>>
}
