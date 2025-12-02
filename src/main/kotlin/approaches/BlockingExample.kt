package approaches

import Repository
import drawSmiley
import httpGet
import okhttp3.OkHttpClient
import parseProjectStructure
import parseReposResponse
import kotlin.collections.first
import kotlin.concurrent.thread

fun main() {
    val client = OkHttpClient()
    val githubUser = "JetBrains"
    val dependency = "org.jetbrains.kotlin"

    thread {
        val reposResponse = fetchRepos(client, githubUser)
        val repoName = reposResponse.first().name

        val contentsResponse = fetchRepoContents(client, githubUser, repoName)
        val buildFilePath = contentsResponse.first { it.contains("build.gradle.kts") }

        val fileContent = fetchFileContent(client, githubUser, repoName, buildFilePath)
        println("contains kotlin dependency: ${fileContent.contains(dependency)}")
    }

    drawSmiley()
}















private fun fetchRepos(client: OkHttpClient, githubUser: String): List<Repository> {
    return httpGet(client, "https://api.github.com/users/$githubUser/repos").parseReposResponse()
}

private fun fetchRepoContents(
    client: OkHttpClient,
    githubUser: String,
    repoName: String,
): List<String> {
    return httpGet(client, "https://api.github.com/repos/$githubUser/$repoName/contents").parseProjectStructure()
}

private fun fetchFileContent(
    client: OkHttpClient,
    githubUser: String,
    repoName: String,
    filePath: String,
): String {
    return httpGet(client, "https://raw.githubusercontent.com/$githubUser/$repoName/$filePath")
}
