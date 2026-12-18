// 이 파일이 속한 폴더(패키지) 이름. 같은 패키지라서 ReferenceExamples.kt의 fetchTitle 등을 import 없이 쓸 수 있다.
package com.kdt.kotlin.lesson07

import kotlinx.coroutines.CancellationException // "작업이 취소됐다"는 것을 알리는 특별한 예외
import kotlinx.coroutines.async                 // 작업을 시작하고 결과 영수증(Deferred)을 돌려주는 함수
import kotlinx.coroutines.coroutineScope        // 자식 작업들을 묶는 울타리. 하나가 실패하면 나머지도 취소된다
import kotlinx.coroutines.delay                 // 스레드를 막지 않고 잠깐 쉬는 함수
import kotlinx.coroutines.runBlocking           // 일반 main에서 코루틴 세계로 들어가는 입구

// 필수 제목 2개를 가져오는 함수. 하나라도 실패하면 전체가 실패한다.
suspend fun loadRequiredTitles(): ReferenceTitles = coroutineScope {
    // 첫 조회는 결과 대신 예외가 발생하는 상황을 재현한다.
    // async<String>은 "이 작업은 String 결과를 낸다"고 타입을 직접 적어 준 것이다.
    // (블록이 throw로 끝나서 Kotlin이 타입을 추측할 수 없기 때문)
    val first = async<String> {
        delay(100L) // 0.1초 뒤에
        // 일부러 에러를 던진다. IllegalStateException은 "지금 상태에서는 할 수 없다"는 뜻의 기본 예외다.
        throw IllegalStateException("첫 번째 참고글 조회 실패")
    }
    // 같은 범위의 자식이므로 첫 조회에서 오류가 발생하면 이 작업도 취소된다.
    // (두 번째 작업은 600ms가 걸리는데, 100ms 시점에 첫 번째가 실패해서 중간에 취소된다.)
    val second = async {
        try {
            fetchTitle(2) // 0.6초짜리 조회. 기다리는 도중에 취소 신호를 받는다.
        } catch (ex: CancellationException) {
            // 취소되면 대기하던 자리에서 CancellationException이 발생해 여기로 온다.
            println("두 번째 작업 취소")
            throw ex // 취소를 정상 결과로 바꾸지 않고 전달한다. (삼켜 버리면 취소가 제대로 안 끝난다)
        } finally {
            // 정상 종료든 취소든 반드시 실행된다. 뒷정리를 하는 자리다.
            println("두 번째 작업 정리")
        }
    }
    // first.await()에서 첫 번째 작업의 예외가 다시 던져진다. 그래서 ReferenceTitles는 만들어지지 않는다.
    ReferenceTitles(first.await(), second.await())
}

fun main() = runBlocking {
    try {
        // 자식 작업의 정리가 끝난 뒤 도착한 예외를 범위 바깥의 catch에서 받는다.
        // 즉 "두 번째 작업 취소/정리"가 먼저 출력되고, 그다음에 예외가 이 try까지 올라온다.
        loadRequiredTitles()
    } catch (ex: CancellationException) {
        // 취소 예외는 처리하지 않고 그대로 위로 전달한다. (취소는 "오류"가 아니라 정상적인 중단 신호다)
        // 이 catch를 아래 catch보다 먼저 둔다.
        throw ex
    } catch (ex: IllegalStateException) {
        // 첫 번째 작업이 던진 진짜 오류를 여기서 처리한다. ex.message는 오류 메시지 문자열이다.
        println("오류 처리: ${ex.message}")
    }
    // 오류를 catch로 처리했으므로 프로그램이 죽지 않고 다음 줄이 실행된다.
    println("호출자에서 다음 작업 진행")
}
