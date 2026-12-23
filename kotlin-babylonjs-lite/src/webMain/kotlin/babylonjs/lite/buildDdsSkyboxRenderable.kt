// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Build a DDS cube skybox as a complete Renderable (order 0). */

external fun buildDdsSkyboxRenderable(
    scene: SceneContext,
    skyHalfSize: Double,
    rootPosition: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    primaryColor: js.array.Tuple3<JsNumber, JsNumber, JsNumber>,
    skyboxTextureUrl: String? = definedExternally,
    enableNoise: Boolean? = definedExternally,
): js.promise.Promise<Renderable>
