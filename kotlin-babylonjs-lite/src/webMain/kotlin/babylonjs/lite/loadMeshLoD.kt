// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Load, validate, and prepare a MeshLoD asset. Resolves only after the header,
 *  directory, required metadata, hierarchy validation, and pinned coarse pages
 *  are validated, decoded, and uploaded; fine pages stream afterwards. Invalid
 *  options reject with `MLOD_INVALID_OPTION` before any network work. */

external fun loadMeshLoD(
    engine: EngineContext,
    source: MeshLoDSource,
    options: MeshLoDLoadOptions? = definedExternally,
): js.promise.Promise<MeshLoDAsset>
