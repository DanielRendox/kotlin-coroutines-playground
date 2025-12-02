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

    fetchRepos(client, githubUser) { reposResponse ->
        val repoName = reposResponse.first().name
        fetchRepoContents(client, githubUser, repoName) { contentsResponse ->
            val buildFilePath = contentsResponse.first { it.contains("build.gradle.kts") }
            fetchFileContent(client, githubUser, repoName, buildFilePath) { fileContent ->
                println("contains kotlin dependency: ${fileContent.contains(dependency)}")
            }
        }
    }

    drawSmiley()
}














// TODO NOTICE THAT YOU DON'T UNDERSTAND WHAT THE FUNCTION RETURNS
private fun fetchRepos(client: OkHttpClient, githubUser: String, callback: (List<Repository>) -> Unit) {
    thread {
        val reposResponse = httpGet(client, "https://api.github.com/users/$githubUser/repos").parseReposResponse()
        callback(reposResponse)
        callback(reposResponse)
        callback(reposResponse)
        callback(reposResponse)

    }
}

private fun fetchRepoContents(client: OkHttpClient, githubUser: String, repoName: String, callback: (List<String>) -> Unit) {
    thread {
        val contentsResponse =
            httpGet(client, "https://api.github.com/repos/$githubUser/$repoName/contents").parseProjectStructure()
        callback(contentsResponse)
    }
}

private fun fetchFileContent(
    client: OkHttpClient,
    githubUser: String,
    repoName: String,
    filePath: String,
    callback: (String) -> Unit
) {
    thread {
        val fileContent = httpGet(client, "https://raw.githubusercontent.com/$githubUser/$repoName/$filePath")
        callback("org.jetbrains.kotlin")
    }
}
