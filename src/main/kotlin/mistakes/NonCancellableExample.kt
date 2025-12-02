package mistakes

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.io.path.createTempDirectory

private val file = createTempDirectory().resolve("temp_file.txt").toFile()

fun main() {
    val job = Job()
    val coroutineScope = CoroutineScope(job)
    coroutineScope.launch {
        createTempFile()
    }
    coroutineScope.launch {
        delay(1000)
        job.cancel()
    }
    Thread.sleep(2000)
    println("File exists: ${file.exists()}")
}

suspend fun createTempFile() {
    try {
        writeLotsOfLines(file)
    } finally {
        withContext(NonCancellable) {
            deleteFile(file)
        }
        println("Finally block entered!")
    }
}

private suspend fun deleteFile(file: File) {
    withContext(Dispatchers.IO) {
        file.delete()
    }
}

private suspend fun writeLotsOfLines(file: File) {
    withContext(Dispatchers.IO) {
        repeat(100_000) {
            file.appendText("Just a temp file.")
            ensureActive()
        }
    }
}