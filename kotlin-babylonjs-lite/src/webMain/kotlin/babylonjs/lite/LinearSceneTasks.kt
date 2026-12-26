// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** The phases of a linear HDR scene render task, exposed as frame-graph tasks. */

@JsPlainObject
external interface LinearSceneTasks {
    /** Linear HDR target (`rgba16float`, at the surface's sample count) that the three scene tasks render into. */

    val sceneTexture: RenderTarget

    /** The scene's default render task. It now draws opaque and direct renderables only. */

    val opaqueTask: Task

    /** Runs the render task's after-opaque phase (volumetric fog: volume and composite) when installed and enabled. */

    val afterOpaqueTask: Task

    /** Draws the scene's transparent renderables, back to front, over `sceneTexture`. */

    val transparentTask: Task

    /** Final image processing of `source` into the scene's surface. */

    val imageProcessingTask: Task

    /** Linear `rgba16float` colour to present at the surface's dimensions, single-sample or multisampled.
     *  Must be built when set after the first record. Defaults to `sceneTexture`. */

    var source: RenderTarget
}
