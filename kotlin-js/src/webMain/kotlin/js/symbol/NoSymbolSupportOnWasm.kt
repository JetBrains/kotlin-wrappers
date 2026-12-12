package js.symbol

import kotlin.annotation.AnnotationTarget.FUNCTION

@OptionalExpectation
@Retention(AnnotationRetention.BINARY)
@Target(FUNCTION)
internal expect annotation class NoSymbolSupportOnWasm()
