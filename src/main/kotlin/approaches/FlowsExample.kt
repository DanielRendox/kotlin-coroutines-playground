//package approaches
//
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.flow.Flow
//import kotlinx.coroutines.flow.filter
//import kotlinx.coroutines.flow.flow
//import kotlinx.coroutines.flow.map
//
//suspend fun main() {
//
//    val flow = runTimer()
//    flow
//        .filter {  }
//        .map {  }
//        .collect { println(it) }
//}
//
//fun runTimer(): Flow<Int> = flow {
//    repeat(10) {
//        delay(1000)
//        emit(it + 1)
//    }
//}