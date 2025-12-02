import kotlinx.coroutines.Job
import okhttp3.OkHttpClient
import kotlin.concurrent.thread

fun String.parseReposResponse(): List<Repository> = listOf(Repository("kotlin"))
fun String.parseProjectStructure(): List<String> = listOf("build.gradle.kts")

fun drawSmiley() {
    val smiley = listOf(
        "  *****  ",
        " *     * ",
        "*  O O  *",
        "*   ^   *",
        "* \\___/ *",
        " *     * ",
        "  *****  "
    )
    for (line in smiley) {
        println(line)
    }
}

fun navigateBack(job: Job) {
    job.cancel()
}


fun httpGet(client: OkHttpClient, url: String): String {
    Thread.sleep(2000)
    return "org.jetbrains.kotlin"
}

data class Repository(
    val name: String,
)
