// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Replaces the environment specular of PBR surfaces by screen-space reflections, in linear HDR. */

external interface ScreenSpaceReflectionCompositeTask : Task {
    val reflections: ScreenSpaceReflectionTask
    val specularTexture: RenderTarget
    val colorTexture: RenderTarget

    /** Linear HDR `rgba16float` composite, the size of `colorTexture`; tone-map it (e.g. `createImageProcessingTask`). */

    val outputTexture: RenderTarget

    /** Mutable share of the environment specular the reflections replace (see the config). */

    var strength: Double
}
