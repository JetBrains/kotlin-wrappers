// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/**
 * Create the attachment description of the PBR environment-specular geometry output, to list in a geometry renderer's
 * `textureDescriptions` (its texture is then `geometryEnvironmentSpecularTexture`). The first call installs the output's
 * support (descriptor, writer and PBR extension), so call it before creating that renderer. Unorm8 RGBA: the share of
 * the real color that is environment specular (rgb) and that term's specular occlusion (a). Requesting it makes the
 * pass's real PBR color linear (before exposure, tone mapping and fog); it supports PBR materials only. Feed it to
 * {@link createScreenSpaceReflectionCompositeTask}.
 */

external fun createEnvironmentSpecularTextureDescription(): GeometryRendererTextureDescription
