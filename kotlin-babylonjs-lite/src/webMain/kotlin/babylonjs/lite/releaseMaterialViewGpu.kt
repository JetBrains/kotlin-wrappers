// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Abandon a ShaderMaterial view after detaching all its draws. Only its own custom buffer is
 * retired; source/borrowed state and shared bindings remain alive. Recreate a view to use it again. */

external fun releaseMaterialViewGpu(engine: EngineContext, view: MaterialView)
