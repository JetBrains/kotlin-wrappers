// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Immutable provenance and hierarchy summary parsed from the `.mlod` header. */

@JsPlainObject
external interface MeshLoDMetadata {
    val formatMajor: Double
    val formatMinor: Double
    val toolVersion: String
    val meshoptimizerRevision: String
    val cgltfRevision: String
    val sourceSha256: String
    val buildFingerprintSha256: String
    val meshIndex: Double
    val primitiveIndex: Double
    val sourceTriangleCount: Double
    val hierarchyTriangleCount: Double
    val clusterCount: Double
    val groupCount: Double
    val hierarchyNodeCount: Double
    val hierarchyDepth: Double
    val pageCount: Double
    val pinnedPageCount: Double
    val boundsMin: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
    val boundsMax: js.array.Tuple3<JsNumber, JsNumber, JsNumber>
}
