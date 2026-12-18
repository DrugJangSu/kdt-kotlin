// 이 파일이 속한 폴더(패키지) 이름. 주소 같은 역할이다.
package com.kdt.kotlin.lesson07

// 코루틴 라이브러리에서 쓸 도구를 가져온다.
import kotlinx.coroutines.async          // 작업을 시작하고 "결과 영수증(Deferred)"을 돌려주는 함수
import kotlinx.coroutines.awaitAll       // 여러 영수증의 결과를 한꺼번에 기다리는 함수
import kotlinx.coroutines.coroutineScope // 코루틴들을 묶는 울타리. 안의 작업이 다 끝나야 빠져나온다
import kotlinx.coroutines.delay          // 스레드를 막지 않고 잠깐 쉬는 함수

// data class: 데이터를 담는 용도의 클래스. toString(), equals() 등이 자동으로 만들어진다.
// 여기서는 제목 2개를 한 묶음으로 들고 다니기 위해 쓴다.
data class ReferenceTitles(val first: String, val second: String)

// suspend: 중간에 멈췄다가 이어질 수 있는 함수. (delay를 쓰려면 필요하다)
// 번호(id)를 받아 제목 문자열을 돌려주는 "가짜 서버 요청"이다.
suspend fun fetchTitle(id: Int): String {
    // require: 조건이 거짓이면 에러(IllegalArgumentException)를 던진다.
    // id in 1..2 는 "id가 1 이상 2 이하인가?"라는 뜻이다. 3을 넣으면 에러가 난다.
    require(id in 1..2) { "참고글 번호는 1 또는 2여야 합니다." }
    // 실제 HTTP 요청 없이, 서로 다른 응답 대기 시간을 재현한다.
    // Kotlin에서는 if도 값을 돌려주는 식이라 delay 안에 바로 쓸 수 있다.
    // id가 1이면 0.4초, 아니면 0.6초 쉰다. (L은 Long 타입 숫자 표시)
    delay(if (id == 1) 400L else 600L)
    // "$id"는 문자열 안에 변수 값을 끼워 넣는 문법이다. id가 1이면 "참고글 1"이 된다.
    return "참고글 $id"
}

// [순차 실행] 하나가 끝나야 다음을 시작한다. 걸리는 시간: 400 + 600 = 약 1000ms
suspend fun loadSequential(): ReferenceTitles {
    // 첫 호출이 결과를 반환한 뒤 다음 줄의 두 번째 호출을 시작한다.
    val first = fetchTitle(1)  // 0.4초 기다린 뒤 결과를 받는다.
    val second = fetchTitle(2) // 그다음에야 시작해서 0.6초 기다린다.
    return ReferenceTitles(first, second) // 두 결과를 한 묶음으로 만들어 돌려준다.
}

// [동시 실행] 두 작업을 함께 시작한다. 걸리는 시간: 둘 중 긴 쪽인 약 600ms
// "= coroutineScope { ... }"는 함수 본문이 이 블록 하나라는 뜻이고,
// 블록의 마지막 줄이 함수의 반환값이 된다.
suspend fun loadConcurrent(): ReferenceTitles = coroutineScope {
    // await 전에 두 작업을 모두 시작해야 대기 시간이 겹친다.
    // async는 작업을 시작만 하고 기다리지 않는다. 대신 나중에 결과를 받을 영수증을 돌려준다.
    val first = async { fetchTitle(1) }  // 1번 작업 출발
    val second = async { fetchTitle(2) } // 1번이 끝나길 기다리지 않고 2번도 바로 출발
    // 두 작업은 이미 시작했다. await는 각각의 문자열이 준비되기를 기다린다.
    // (주의: async { ... }.await()처럼 시작하자마자 await하면 순차 실행과 똑같아진다.)
    // 이 줄이 블록의 마지막 줄이므로 반환값이 된다.
    ReferenceTitles(first.await(), second.await())
}

// [여러 개 동시 실행] 번호가 몇 개든 전부 동시에 시작한다.
suspend fun loadMany(ids: List<Int>): List<String> = coroutineScope {
    // 입력 번호마다 자식 작업을 먼저 만들고 결과 핸들을 입력 순서대로 담는다.
    // map은 목록의 각 원소를 다른 것으로 바꿔 새 목록을 만든다.
    // 여기서는 번호마다 async로 작업을 시작하고, 영수증들을 모은 목록이 pending이다.
    val pending = ids.map { id -> async { fetchTitle(id) } }
    // 먼저 끝난 순서와 관계없이 받은 작업 순으로 결과를 모은다.
    // 즉 결과 순서는 ids의 순서 그대로다. (예: [2, 1]을 넣으면 ["참고글 2", "참고글 1"])
    pending.awaitAll()
}
