// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** Override the URL of the KTX2/Basis decoder script (and, optionally, the URLs of the WASM/JS transcoder
 *  modules it pulls). Call before the first KHR_texture_basisu texture loads. */

external fun setKtx2DecoderUrl(
    url: String,
    wasmUrls: (js.objects.Record<JsString, js.objects.Record<JsString, JsString>>)? = definedExternally,
)
