// Automatically generated - do not modify!

package react.dom.html

import web.dom.Element
import web.html.Blocking
import web.http.CrossOrigin
import web.http.FetchPriority
import web.http.ReferrerPolicy
import web.mime.MimeType

external interface LinkHTMLAttributes<T : Element> : HTMLAttributes<T> {
    var `as`: String?
    var blocking: Blocking?
    var crossOrigin: CrossOrigin?
    var fetchPriority: FetchPriority?
    var href: String?
    var hrefLang: String?
    var integrity: String?
    var media: String?
    var imageSrcSet: String?
    var imageSizes: String?
    var referrerPolicy: ReferrerPolicy?
    var sizes: String?
    var type: MimeType?
    var charSet: String?

    // React props
    var precedence: String?
}
