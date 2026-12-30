// Automatically generated - do not modify!

package node.crypto

@js.union.JsUnion
sealed /* union */
external interface KeyFormat {
    sealed interface mlDsa : KeyFormat

    sealed interface mlKem : KeyFormat

    sealed interface slhDsa : KeyFormat

    sealed interface pem : KeyFormat

    sealed interface der : KeyFormat

    sealed interface jwk : KeyFormat
}

inline val KeyFormat.Companion.pem: KeyFormat.pem
    get() = js.reflect.unsafeCast("pem")

inline val KeyFormat.Companion.der: KeyFormat.der
    get() = js.reflect.unsafeCast("der")

inline val KeyFormat.Companion.jwk: KeyFormat.jwk
    get() = js.reflect.unsafeCast("jwk")
