package js.symbol

import kotlin.annotation.AnnotationTarget.FUNCTION

@OptionalExpectation
@Retention(AnnotationRetention.BINARY)
@Target(FUNCTION)
expect annotation class NoSymbolSupportOnWasm()
