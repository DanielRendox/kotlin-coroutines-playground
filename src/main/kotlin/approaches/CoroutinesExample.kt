package approaches

import Repository
import drawSmiley
import httpGet
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import parseProjectStructure
import parseReposResponse
import kotlin.collections.first

fun main() {
    val client = OkHttpClient()
    val githubUser = "JetBrains"
    val dependency = "org.jetbrains.kotlin"

    val job = Job()
    val coroutineScope = CoroutineScope(job)



    coroutineScope.launch {
        val reposResponse = fetchRepos(client, githubUser)
        val repoName = reposResponse.first().name

        val contentsResponse = fetchRepoContents(client, githubUser, repoName)
        val buildFilePath = contentsResponse.first { it.contains("build.gradle.kts") }

        val fileContent = fetchFileContent(client, githubUser, repoName, buildFilePath)
        println("contains kotlin dependency: ${fileContent.contains(dependency)}")
    }

    drawSmiley()
    runBlocking { job.join() }
}
















private suspend fun fetchRepos(client: OkHttpClient, githubUser: String): List<Repository> = withContext(Dispatchers.IO) {
    httpGet(client, "https://api.github.com/users/$githubUser/repos").parseReposResponse()
}

private suspend fun fetchRepoContents(
    client: OkHttpClient,
    githubUser: String,
    repoName: String,
): List<String> = withContext(Dispatchers.IO) {
    httpGet(client, "https://api.github.com/repos/$githubUser/$repoName/contents").parseProjectStructure()
}

private suspend fun fetchFileContent(
    client: OkHttpClient,
    githubUser: String,
    repoName: String,
    filePath: String,
): String = withContext(Dispatchers.IO) {
    httpGet(client, "https://raw.githubusercontent.com/$githubUser/$repoName/$filePath")
}
