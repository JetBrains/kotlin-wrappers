// Automatically generated - do not modify!

package node.dns

@js.union.JsUnion
sealed /* union */
external interface ResourceRecordType {
    sealed interface StringRecord : ResourceRecordType

    sealed interface A :
        ResourceRecordType,
        StringRecord

    sealed interface AAAA :
        ResourceRecordType,
        StringRecord

    sealed interface CNAME :
        ResourceRecordType,
        StringRecord

    sealed interface NS :
        ResourceRecordType,
        StringRecord

    sealed interface PTR :
        ResourceRecordType,
        StringRecord

    sealed interface ANY : ResourceRecordType

    sealed interface CAA : ResourceRecordType

    sealed interface MX : ResourceRecordType

    sealed interface NAPTR : ResourceRecordType

    sealed interface SOA : ResourceRecordType

    sealed interface SRV : ResourceRecordType

    sealed interface TLSA : ResourceRecordType

    sealed interface TXT : ResourceRecordType
}

inline val ResourceRecordType.Companion.A: ResourceRecordType.A
    get() = js.reflect.unsafeCast("A")

inline val ResourceRecordType.Companion.AAAA: ResourceRecordType.AAAA
    get() = js.reflect.unsafeCast("AAAA")

inline val ResourceRecordType.Companion.CNAME: ResourceRecordType.CNAME
    get() = js.reflect.unsafeCast("CNAME")

inline val ResourceRecordType.Companion.NS: ResourceRecordType.NS
    get() = js.reflect.unsafeCast("NS")

inline val ResourceRecordType.Companion.PTR: ResourceRecordType.PTR
    get() = js.reflect.unsafeCast("PTR")

inline val ResourceRecordType.Companion.ANY: ResourceRecordType.ANY
    get() = js.reflect.unsafeCast("ANY")

inline val ResourceRecordType.Companion.CAA: ResourceRecordType.CAA
    get() = js.reflect.unsafeCast("CAA")

inline val ResourceRecordType.Companion.MX: ResourceRecordType.MX
    get() = js.reflect.unsafeCast("MX")

inline val ResourceRecordType.Companion.NAPTR: ResourceRecordType.NAPTR
    get() = js.reflect.unsafeCast("NAPTR")

inline val ResourceRecordType.Companion.SOA: ResourceRecordType.SOA
    get() = js.reflect.unsafeCast("SOA")

inline val ResourceRecordType.Companion.SRV: ResourceRecordType.SRV
    get() = js.reflect.unsafeCast("SRV")

inline val ResourceRecordType.Companion.TLSA: ResourceRecordType.TLSA
    get() = js.reflect.unsafeCast("TLSA")

inline val ResourceRecordType.Companion.TXT: ResourceRecordType.TXT
    get() = js.reflect.unsafeCast("TXT")
