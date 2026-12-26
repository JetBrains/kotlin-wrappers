// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Options for `createPolyhedronData`. Subset of Babylon's CreatePolyhedron. */

@JsPlainObject
external interface PolyhedronOptions {
    /** Preset index 0-14. 0=Tetrahedron, 1=Octahedron, 2=Dodecahedron,
     *  3=Icosahedron, 4=Rhombicuboctahedron, 5=TriangularPrism, 6=PentagonalPrism,
     *  7=HexagonalPrism, 8=SquarePyramid(J1), 9=PentagonalPyramid(J2),
     *  10=TriangularDipyramid(J12), 11=PentagonalDipyramid(J13),
     *  12=ElongatedSquareDipyramid(J15), 13=ElongatedPentagonalDipyramid(J16),
     *  14=ElongatedPentagonalCupola(J20). Default 0. */

    var type: Double?
    var size: Double?
    var sizeX: Double?
    var sizeY: Double?
    var sizeZ: Double?
    var flat: Boolean?
}
