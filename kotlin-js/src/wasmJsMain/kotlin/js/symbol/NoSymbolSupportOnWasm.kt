package js.symbol

import kotlin.RequiresOptIn.Level.ERROR
import kotlin.annotation.AnnotationTarget.FUNCTION

@RequiresOptIn(level = ERROR)
@Retention(AnnotationRetention.BINARY)
@Target(FUNCTION)
internal actual annotation class NoSymbolSupportOnWasm
