package mistakes

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

fun main() {
    val job = Job()
    val coroutineScope = CoroutineScope(job)
    coroutineScope.launch {
        try {
            delay(1000)
            println("The answer is ${10 / 0}")
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            println("Oops, that didn't work: $e")
        }
    }
    job.cancel()
    Thread.sleep(2000)
}
