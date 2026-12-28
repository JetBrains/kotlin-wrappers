// Automatically generated - do not modify!

package web.authn

import js.reflect.unsafeCast
import js.union.JsUnion

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/authenticatorAttachment)
 */
@JsUnion
sealed /* union */
external interface AuthenticatorAttachment

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/authenticatorAttachment#cross-platform)
 */
inline val AuthenticatorAttachment.Companion.crossPlatform: AuthenticatorAttachment
    get() = unsafeCast("cross-platform")

/**
 * [MDN Reference](https://developer.mozilla.org/docs/Web/API/PublicKeyCredential/authenticatorAttachment#platform)
 */
inline val AuthenticatorAttachment.Companion.platform: AuthenticatorAttachment
    get() = unsafeCast("platform")
