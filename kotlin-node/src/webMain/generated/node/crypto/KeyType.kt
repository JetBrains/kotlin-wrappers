// Automatically generated - do not modify!

package node.crypto

@js.union.JsUnion
sealed /* union */
external interface KeyType {
    sealed interface mlDsa : KeyType

    sealed interface mlKem : KeyType

    sealed interface slhDsa : KeyType

    sealed interface dh : KeyType

    sealed interface dsa : KeyType

    sealed interface ec : KeyType

    sealed interface ed25519 : KeyType

    sealed interface ed448 : KeyType

    sealed interface mlDsa44 :
        KeyType,
        mlDsa

    sealed interface mlDsa65 :
        KeyType,
        mlDsa

    sealed interface mlDsa87 :
        KeyType,
        mlDsa

    sealed interface mlKem1024 :
        KeyType,
        mlKem

    sealed interface mlKem512 :
        KeyType,
        mlKem

    sealed interface mlKem768 :
        KeyType,
        mlKem

    sealed interface rsaPss : KeyType

    sealed interface rsa : KeyType

    sealed interface slhDsaSha2128f :
        KeyType,
        slhDsa

    sealed interface slhDsaSha2128s :
        KeyType,
        slhDsa

    sealed interface slhDsaSha2192f :
        KeyType,
        slhDsa

    sealed interface slhDsaSha2192s :
        KeyType,
        slhDsa

    sealed interface slhDsaSha2256f :
        KeyType,
        slhDsa

    sealed interface slhDsaSha2256s :
        KeyType,
        slhDsa

    sealed interface slhDsaShake128f :
        KeyType,
        slhDsa

    sealed interface slhDsaShake128s :
        KeyType,
        slhDsa

    sealed interface slhDsaShake192f :
        KeyType,
        slhDsa

    sealed interface slhDsaShake192s :
        KeyType,
        slhDsa

    sealed interface slhDsaShake256f :
        KeyType,
        slhDsa

    sealed interface slhDsaShake256s :
        KeyType,
        slhDsa

    sealed interface x25519 : KeyType

    sealed interface x448 : KeyType
}

inline val KeyType.Companion.dh: KeyType.dh
    get() = js.reflect.unsafeCast("dh")

inline val KeyType.Companion.dsa: KeyType.dsa
    get() = js.reflect.unsafeCast("dsa")

inline val KeyType.Companion.ec: KeyType.ec
    get() = js.reflect.unsafeCast("ec")

inline val KeyType.Companion.ed25519: KeyType.ed25519
    get() = js.reflect.unsafeCast("ed25519")

inline val KeyType.Companion.ed448: KeyType.ed448
    get() = js.reflect.unsafeCast("ed448")

inline val KeyType.Companion.mlDsa44: KeyType.mlDsa44
    get() = js.reflect.unsafeCast("ml-dsa-44")

inline val KeyType.Companion.mlDsa65: KeyType.mlDsa65
    get() = js.reflect.unsafeCast("ml-dsa-65")

inline val KeyType.Companion.mlDsa87: KeyType.mlDsa87
    get() = js.reflect.unsafeCast("ml-dsa-87")

inline val KeyType.Companion.mlKem1024: KeyType.mlKem1024
    get() = js.reflect.unsafeCast("ml-kem-1024")

inline val KeyType.Companion.mlKem512: KeyType.mlKem512
    get() = js.reflect.unsafeCast("ml-kem-512")

inline val KeyType.Companion.mlKem768: KeyType.mlKem768
    get() = js.reflect.unsafeCast("ml-kem-768")

inline val KeyType.Companion.rsaPss: KeyType.rsaPss
    get() = js.reflect.unsafeCast("rsa-pss")

inline val KeyType.Companion.rsa: KeyType.rsa
    get() = js.reflect.unsafeCast("rsa")

inline val KeyType.Companion.slhDsaSha2128f: KeyType.slhDsaSha2128f
    get() = js.reflect.unsafeCast("slh-dsa-sha2-128f")

inline val KeyType.Companion.slhDsaSha2128s: KeyType.slhDsaSha2128s
    get() = js.reflect.unsafeCast("slh-dsa-sha2-128s")

inline val KeyType.Companion.slhDsaSha2192f: KeyType.slhDsaSha2192f
    get() = js.reflect.unsafeCast("slh-dsa-sha2-192f")

inline val KeyType.Companion.slhDsaSha2192s: KeyType.slhDsaSha2192s
    get() = js.reflect.unsafeCast("slh-dsa-sha2-192s")

inline val KeyType.Companion.slhDsaSha2256f: KeyType.slhDsaSha2256f
    get() = js.reflect.unsafeCast("slh-dsa-sha2-256f")

inline val KeyType.Companion.slhDsaSha2256s: KeyType.slhDsaSha2256s
    get() = js.reflect.unsafeCast("slh-dsa-sha2-256s")

inline val KeyType.Companion.slhDsaShake128f: KeyType.slhDsaShake128f
    get() = js.reflect.unsafeCast("slh-dsa-shake-128f")

inline val KeyType.Companion.slhDsaShake128s: KeyType.slhDsaShake128s
    get() = js.reflect.unsafeCast("slh-dsa-shake-128s")

inline val KeyType.Companion.slhDsaShake192f: KeyType.slhDsaShake192f
    get() = js.reflect.unsafeCast("slh-dsa-shake-192f")

inline val KeyType.Companion.slhDsaShake192s: KeyType.slhDsaShake192s
    get() = js.reflect.unsafeCast("slh-dsa-shake-192s")

inline val KeyType.Companion.slhDsaShake256f: KeyType.slhDsaShake256f
    get() = js.reflect.unsafeCast("slh-dsa-shake-256f")

inline val KeyType.Companion.slhDsaShake256s: KeyType.slhDsaShake256s
    get() = js.reflect.unsafeCast("slh-dsa-shake-256s")

inline val KeyType.Companion.x25519: KeyType.x25519
    get() = js.reflect.unsafeCast("x25519")

inline val KeyType.Companion.x448: KeyType.x448
    get() = js.reflect.unsafeCast("x448")
