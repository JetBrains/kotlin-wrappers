// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Updatable scene uniforms — called once per frame before any draw calls.
 *  Multiple renderables may share a scene UBO; only one updater is needed per UBO. */

external interface SceneUniformUpdater {
    /** Write per-frame camera/light/fog data to the scene UBO. */

    fun update(engine: EngineContext)
}
