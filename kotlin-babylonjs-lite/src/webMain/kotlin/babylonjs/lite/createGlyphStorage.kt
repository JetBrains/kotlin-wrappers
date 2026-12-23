// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Build a `GlyphStorage`. If `initial` is provided, each curve-set is packed into its
 *  own atlas synchronously. The passed inner maps are *adopted* by the storage — the
 *  caller must not mutate them directly afterward (use `updateGlyphStorage` instead). */

external fun createGlyphStorage(initial: (js.collections.JsMap<JsString, js.collections.JsMap<JsNumber, GlyphCurves>>)? = definedExternally): GlyphStorage
