// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Mark a material source (or one of its views) as needing UBO re-upload.
 *  The source owns a monotonic version so multiple renderables/views can observe
 *  the same mutation independently without racing on a single cleared boolean. */

external fun markMaterialUboDirty(materialOrView: Material)
