// Automatically generated - do not modify!

@file:JsModule("@babylonjs/lite")

package babylonjs.lite

/** WGSL source explicitly marked for build-time processing. * /

/ ** Resolve when the texture's first native or SVG upload succeeds. A failed first
 *  native upload (such as a newly hosted element's transient "No cached paint
 *  record") is retried quietly on up to 8 paints, even with `autoUpdate: false`,
 *  before the promise rejects; a persistent non-paint-record error is then also
 *  thrown once from that last paint. It also rejects when no upload path exists
 *  or the texture is disposed first. */

external fun whenHtmlTextureReady(tex: HtmlTexture2D): js.promise.Promise<js.void.Void>
