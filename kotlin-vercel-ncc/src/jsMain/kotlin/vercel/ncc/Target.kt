package vercel.ncc

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface Target

inline val Target.Companion.es2015: Target
    get() = unsafeCast("es2015")

inline val Target.Companion.es2016: Target
    get() = unsafeCast("es2016")

inline val Target.Companion.es2017: Target
    get() = unsafeCast("es2017")

inline val Target.Companion.es2018: Target
    get() = unsafeCast("es2018")

inline val Target.Companion.es2019: Target
    get() = unsafeCast("es2019")

inline val Target.Companion.es2020: Target
    get() = unsafeCast("es2020")

inline val Target.Companion.es2021: Target
    get() = unsafeCast("es2021")

inline val Target.Companion.es2022: Target
    get() = unsafeCast("es2022")

inline val Target.Companion.es2023: Target
    get() = unsafeCast("es2023")

inline val Target.Companion.es2024: Target
    get() = unsafeCast("es2024")

inline val Target.Companion.esnext: Target
    get() = unsafeCast("esnext")
