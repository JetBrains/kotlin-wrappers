// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create a task that draws procedural dust motes lit by the fog: each mote scatters the light that the fog scatters at
 * its position, scaled by `intensity`, so motes glint in lit shafts, take the colour of the light and vanish in shadow.
 * Insert it after the fog has run: between `afterOpaqueTask` and `transparentTask` of `splitLinearSceneTasks`, or
 * after the scene task when the scene is not split (the motes are then drawn over transparent surfaces).
 * @param fog - The volumetric fog lighting the motes.
 * @param options - Initial values of the editable fields.
 * @returns The dust task, which adds the motes to the fog's scene target.
 */

external fun createVolumetricFogDustTask(
    fog: VolumetricFog,
    options: VolumetricFogDustOptions? = definedExternally,
): VolumetricFogDustTask
