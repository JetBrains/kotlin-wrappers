// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Parsed graph. Roots are FragmentOutputBlock + VertexOutputBlock (located by className). */

@JsPlainObject
external interface NodeGraph {
    val blocks: js.collections.ReadonlyMap<JsNumber, NodeBlock>

    /** Named overridable inputs (uniform InputBlocks) — name → block id. */

    val namedInputs: js.collections.ReadonlyMap<JsString, JsNumber>

    /** BJS alpha mode (0=DISABLE, 2=COMBINE, …). Determines the GPU blend equation. */

    val alphaMode: Double

    /** Whether the material requires alpha blending at runtime.
     *  Derived from the graph (FragmentOutputBlock.a is connected) plus
     *  JSON-level overrides (`_needAlphaBlending`, `forceAlphaBlending`). */

    val needsAlphaBlending: Boolean

    /** Babylon.js material back-face culling flag. */

    val backFaceCulling: Boolean
}
