// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Configuration of {@link createScreenSpaceReflectionCompositeTask}. */

@JsPlainObject
external interface ScreenSpaceReflectionCompositeTaskConfig {
    var name: String?

    /** Reflections to composite. Their normal and reflectivity inputs must describe the surfaces of `colorTexture`. */

    var reflections: ScreenSpaceReflectionTask

    /** Environment-specular output (`createEnvironmentSpecularTextureDescription`) of the geometry pass that wrote `colorTexture`. */

    var specularTexture: RenderTarget

    /** Linear real color of that geometry pass (its `targetTexture`). Defaults to the reflections' `sourceTexture`. */

    var colorTexture: RenderTarget?

    /** Share of the environment specular the reflections replace: 0 keeps the materials' IBL, 1 (default) replaces it
     *  wherever they are confident. Finite, nonnegative. */

    var strength: Double?
}
