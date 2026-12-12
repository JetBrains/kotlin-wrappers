package js.symbol

import kotlin.RequiresOptIn.Level.ERROR
import kotlin.annotation.AnnotationTarget.FUNCTION

@RequiresOptIn(level = ERROR)
@Retention(AnnotationRetention.BINARY)
@Target(FUNCTION)
actual annotation class NoSymbolSupportOnWasm
