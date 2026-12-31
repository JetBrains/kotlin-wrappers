package js.test

import js.coroutines.internal.IsolatedCoroutineScope
import js.coroutines.promise
import kotlinx.coroutines.CoroutineScope

fun runJsTest(
    block: suspend CoroutineScope.() -> Unit,
): TestResult =
    IsolatedCoroutineScope()
        .promise {
            block()
            null /* undefined */
        }
