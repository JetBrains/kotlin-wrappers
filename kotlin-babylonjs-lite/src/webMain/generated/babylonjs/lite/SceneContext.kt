// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Top-level scene context — pure state, no attached methods. */

@JsPlainObject
external interface SceneContext : RenderingContext_2 {
    /** Factory-created default producer, absent when defaultRenderTask is false. */

    val defaultRenderTask: RenderTask?

    /** Optional display name for tooling and diagnostics. */

    var name: String?

    /** Surface this scene renders into. Set at scene-creation time and immutable
     *  afterwards — the default render task is sized and MSAA-matched to this surface,
     *  and `registerScene` attaches the scene to it. For the engine's primary surface
     *  (the common single-canvas case) this is the engine itself. The owning engine is
     *  reachable via `scene.surface.engine`. */

    val surface: SurfaceContext
    var camera: Camera?
    var lights: js.array.ReadonlyArray<LightBase>
    var imageProcessing: ImageProcessingConfig

    /** All meshes added to the scene (standard + PBR). */

    var meshes: js.array.ReadonlyArray<Mesh>

    /** Animation groups loaded from glTF or created manually. */

    var animationGroups: js.array.ReadonlyArray<AnimationGroup>

    /** Fog configuration. Null = no fog. */

    var fog: FogConfig?

    /** Scene clip plane as (normal.x, normal.y, normal.z, d). Matches Babylon.js Plane `dot(worldPosition, plane) > 0` discard semantics. */

    var clipPlane: ClipPlane?

    /** Shadow generators registered on this scene. */

    var shadowGenerators: js.array.ReadonlyArray<ShadowGenerator>

    /** Background material primaryColor (linear RGB). Default from Babylon createDefaultEnvironment. */

    var environmentPrimaryColor: (js.array.Tuple3<JsNumber, JsNumber, JsNumber>)?

    /** Fixed delta time in ms for deterministic animation. 0 = use real rAF delta. */

    var fixedDeltaMs: Double
}
