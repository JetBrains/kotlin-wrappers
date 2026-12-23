// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Flatten a loaded asset container's entity tree to its renderable `Mesh` nodes
 * (those carrying GPU geometry), matching the flat `meshes` array Babylon.js
 * loaders return. Useful for camera-framing and per-mesh inspection after a load.
 *
 * Tree-shakeable: only callers that import this pull it into their bundle.
 */

external fun getContainerMeshes(container: AssetContainer): js.array.ReadonlyArray<Mesh>
