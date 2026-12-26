// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

import kotlinx.js.JsPlainObject

/** Image processing configuration. */

@JsPlainObject
external interface ImageProcessingConfig {
    var exposure: Double
    var contrast: Double
    var toneMappingEnabled: Boolean

    /**
     * Tone mapping algorithm applied by PBR materials when `toneMappingEnabled` is true.
     * Undefined means the default {@link StandardToneMapping} (exponential). Assign a
     * built-in ({@link StandardToneMapping}, {@link AcesToneMapping}, {@link NeutralToneMapping})
     * or a custom {@link ToneMapping}.
     *
     * This is baked into the PBR shaders at `registerScene()` time. To change it after
     * registration, use `setSceneImageProcessing` so the affected pipelines are rebuilt.
     */

    var toneMapping: ToneMapping?
}
