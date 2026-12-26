// Automatically generated - do not modify!

package babylonjs.lite

import kotlinx.js.JsPlainObject

@JsPlainObject
external interface ImageProcessingConfigPartial {
    val exposure: Double?
    val contrast: Double?
    val toneMappingEnabled: Boolean?

    /**
     * Tone mapping algorithm applied by PBR materials when `toneMappingEnabled` is true.
     * Undefined means the default {@link StandardToneMapping} (exponential). Assign a
     * built-in ({@link StandardToneMapping}, {@link AcesToneMapping}, {@link NeutralToneMapping})
     * or a custom {@link ToneMapping}.
     *
     * This is baked into the PBR shaders at `registerScene()` time. To change it after
     * registration, use `setSceneImageProcessing` so the affected pipelines are rebuilt.
     */

    val toneMapping: ToneMapping?
}
