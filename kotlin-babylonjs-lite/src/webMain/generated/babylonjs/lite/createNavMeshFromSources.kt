// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Build a navmesh from raw CPU geometry sources. This is the non-rendering twin of
 * `createNavMesh`: callers that already own procedural navigation geometry can avoid
 * creating hidden GPU meshes just to feed Recast. */

external fun createNavMeshFromSources(
    plugin: NavigationPlugin,
    sources: js.array.ReadonlyArray<NavMeshSource>,
    params: NavMeshParameters,
)
