// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Create a no-color view over a PBR source material.
 *  The view references the source; material state is never copied. It drops the normal-map and spec-gloss features,
 *  which only shade: the view then needs none of their lazily loaded WGSL, so a group built before the source gained
 *  one of them still composes a view whose bindings match its shader. It also drops refraction: a depth pass has no
 *  scene-colour grab to bind, and a view that kept the bit would wait for one at draw time. */

external fun createPbrNoColorMaterialView(source: PbrMaterialProps): MaterialView
