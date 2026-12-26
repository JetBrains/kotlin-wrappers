// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** NavMesh build parameters (Recast solo / tiled / tile-cache navmesh config). */

@JsPlainObject
external interface NavMeshParameters {
    var cs: Double?
    var ch: Double?
    var walkableSlopeAngle: Double?
    var walkableHeight: Double?
    var walkableClimb: Double?
    var walkableRadius: Double?
    var maxEdgeLen: Double?
    var maxSimplificationError: Double?
    var minRegionArea: Double?
    var mergeRegionArea: Double?
    var maxVertsPerPoly: Double?
    var detailSampleDist: Double?
    var detailSampleMaxError: Double?

    /** Skip reversing winding when extracting positions (right-handed input). */

    var doNotReverseIndices: Boolean?

    /** Tile size for tiled / tile-cache navmesh. Recommended 32-64 for tile cache. */

    var tileSize: Double?

    /**
     * Maximum number of obstacles. If `> 0` the navmesh is built with a tile cache
     * so obstacles can be added/removed dynamically.
     */

    var maxObstacles: Double?

    /** Expected layers per tile for tile-cache navmesh. Default 1. */

    var expectedLayersPerTile: Double?

    /** Off-mesh connection segments (teleports) baked into the navmesh. */

    var offMeshConnections: (js.array.ReadonlyArray<OffMeshConnection>)?

    /** Keep intermediates for debug visualization. */

    var keepIntermediates: Boolean?
}
