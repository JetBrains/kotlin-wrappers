// Automatically generated - do not modify!

package actions.http.client

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface HttpCodes

inline val HttpCodes.Companion.OK: HttpCodes
    get() = unsafeCast(200)

inline val HttpCodes.Companion.MultipleChoices: HttpCodes
    get() = unsafeCast(300)

inline val HttpCodes.Companion.MovedPermanently: HttpCodes
    get() = unsafeCast(301)

inline val HttpCodes.Companion.ResourceMoved: HttpCodes
    get() = unsafeCast(302)

inline val HttpCodes.Companion.SeeOther: HttpCodes
    get() = unsafeCast(303)

inline val HttpCodes.Companion.NotModified: HttpCodes
    get() = unsafeCast(304)

inline val HttpCodes.Companion.UseProxy: HttpCodes
    get() = unsafeCast(305)

inline val HttpCodes.Companion.SwitchProxy: HttpCodes
    get() = unsafeCast(306)

inline val HttpCodes.Companion.TemporaryRedirect: HttpCodes
    get() = unsafeCast(307)

inline val HttpCodes.Companion.PermanentRedirect: HttpCodes
    get() = unsafeCast(308)

inline val HttpCodes.Companion.BadRequest: HttpCodes
    get() = unsafeCast(400)

inline val HttpCodes.Companion.Unauthorized: HttpCodes
    get() = unsafeCast(401)

inline val HttpCodes.Companion.PaymentRequired: HttpCodes
    get() = unsafeCast(402)

inline val HttpCodes.Companion.Forbidden: HttpCodes
    get() = unsafeCast(403)

inline val HttpCodes.Companion.NotFound: HttpCodes
    get() = unsafeCast(404)

inline val HttpCodes.Companion.MethodNotAllowed: HttpCodes
    get() = unsafeCast(405)

inline val HttpCodes.Companion.NotAcceptable: HttpCodes
    get() = unsafeCast(406)

inline val HttpCodes.Companion.ProxyAuthenticationRequired: HttpCodes
    get() = unsafeCast(407)

inline val HttpCodes.Companion.RequestTimeout: HttpCodes
    get() = unsafeCast(408)

inline val HttpCodes.Companion.Conflict: HttpCodes
    get() = unsafeCast(409)

inline val HttpCodes.Companion.Gone: HttpCodes
    get() = unsafeCast(410)

inline val HttpCodes.Companion.TooManyRequests: HttpCodes
    get() = unsafeCast(429)

inline val HttpCodes.Companion.InternalServerError: HttpCodes
    get() = unsafeCast(500)

inline val HttpCodes.Companion.NotImplemented: HttpCodes
    get() = unsafeCast(501)

inline val HttpCodes.Companion.BadGateway: HttpCodes
    get() = unsafeCast(502)

inline val HttpCodes.Companion.ServiceUnavailable: HttpCodes
    get() = unsafeCast(503)

inline val HttpCodes.Companion.GatewayTimeout: HttpCodes
    get() = unsafeCast(504)
