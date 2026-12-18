package mission07

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

data class DebutLineup(val center: String, val vocal: String)

// 1) 없는 번호는 기다리기 전에 먼저 막는다 (06차시 require)
suspend fun fetchMember(id: Int): String {
    require(id in 1..3) { "없는 멤버 번호입니다: $id" }
    return when (id) {
        1 -> { delay(300L); "하늘" }
        2 -> { delay(500L); "민재" }
        else -> { delay(800L); "유나" }
    }
}

// 2) 200ms 뒤 항상 3번
suspend fun fetchFanPickId(): Int {
    delay(200L)
    return 3
}

// 3) 하나 끝나고 다음 (loadSequential 모양)
suspend fun loadLineupSequential(): DebutLineup {
    val center = fetchMember(1)
    val vocal = fetchMember(2)
    return DebutLineup(center, vocal)
}

// 4) 둘 다 시작한 뒤 기다림 (loadConcurrent 모양)
suspend fun loadLineupConcurrent(): DebutLineup = coroutineScope {
    val center = async { fetchMember(1) }   // 🧾 주문표 1
    val vocal = async { fetchMember(2) }    // 🧾 주문표 2 (1번 안 기다리고 바로)
    DebutLineup(center.await(), vocal.await())
}

// 5) 번호를 알아야 이름을 조회할 수 있으니 순서대로
suspend fun loadFanPick(): String {
    val pickId = fetchFanPickId()
    return fetchMember(pickId)
}

// 6) runBlocking은 여기서만
fun main() {
    runBlocking {
        println("순차: ${loadLineupSequential()}")
        println("동시: ${loadLineupConcurrent()}")
        println("최애: ${loadFanPick()}")
    }
}