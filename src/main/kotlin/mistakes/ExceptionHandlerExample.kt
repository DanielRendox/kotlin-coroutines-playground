package mistakes

import drawSmiley
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

fun main() {
    val x = CoroutineExceptionHandler { _, exception ->
        println("Handle $exception")
        drawSmiley()
    }
    val topLevelScope = CoroutineScope(Job()) // TODO USE SUPERVISOR JOB
    topLevelScope.launch(x) {
            launch {
                doSomething()
            }
    }
    Thread.sleep(100)
}

fun doSomething() {
    throw RuntimeException("RuntimeException in doSomething")
}