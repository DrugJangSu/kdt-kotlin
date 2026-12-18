// 이 파일이 속한 폴더(패키지) 이름. 같은 패키지라서 ReferenceExamples.kt의 fetchTitle을 import 없이 쓸 수 있다.
package com.kdt.kotlin.lesson07

import kotlinx.coroutines.cancelAndJoin       // 작업을 취소하고, 실제로 끝날 때까지 기다리는 함수
import kotlinx.coroutines.delay               // 스레드를 막지 않고 잠깐 쉬는 함수
import kotlinx.coroutines.launch              // 새 코루틴(작업)을 시작하는 함수
import kotlinx.coroutines.runBlocking         // 일반 main에서 코루틴 세계로 들어가는 입구
import kotlinx.coroutines.withTimeoutOrNull   // 제한 시간 안에 못 끝나면 취소하고 null을 돌려주는 함수

// 제한 시간(limitMillis, 밀리초) 안에 제목을 가져오는 함수.
// 반환 타입 String? 의 '?'는 "문자열이거나 null(값 없음)일 수 있다"는 뜻이다.
suspend fun loadTitleWithin(limitMillis: Long): String? {
    // 0 이하의 시간은 의미가 없으므로 잘못된 입력이면 에러(IllegalArgumentException)를 던진다.
    require(limitMillis > 0) { "제한 시간은 0보다 커야 합니다." }
    // 이 범위의 제한 시간에 걸리면 조회를 취소하고 null을 반환한다.
    // 시간 안에 끝나면 블록의 마지막 값(제목)이 그대로 반환된다.
    return withTimeoutOrNull(limitMillis) {
        // try-finally: 정상 종료든 취소든 finally 블록은 반드시 실행된다. (뒷정리용)
        try {
            fetchTitle(2) // 정상 완료하려면 대기 시간 600ms가 필요하다.
        } finally {
            // 시간 초과로 취소돼도 이 줄은 실행된다. 파일 닫기, 연결 해제 같은 정리를 여기서 한다.
            println("제한 시간 작업 정리")
        }
    }
}

fun main() = runBlocking {
    // 5초 동안 쉬는 작업을 시작한다. (5_000L의 _는 자릿수 구분용이라 5000과 같다)
    val job = launch {
        delay(5_000L)
        println("이 작업의 완료 결과") // 바로 취소하므로 출력되지 않는다.
    }
    // 먼저 취소를 요청하고 자식이 끝난 것을 확인한 뒤 다음 줄로 간다.
    // cancel만 하면 "취소 요청"만 하고 넘어가지만, cancelAndJoin은 정말 끝날 때까지 기다린다.
    // delay 중인 코루틴은 취소 요청을 받으면 그 자리에서 바로 멈춘다.
    job.cancelAndJoin()
    println("명시적 취소 완료")

    // 제한 시간은 300ms인데 fetchTitle(2)는 600ms가 걸리므로 시간 초과로 취소된다.
    // 이때 "제한 시간 작업 정리"가 먼저 출력되고, title은 null이 된다.
    val title = loadTitleWithin(300L)
    // ?: 는 엘비스 연산자다. 왼쪽이 null이면 오른쪽 값("시간 초과")을 대신 쓴다.
    println("시간 제한 결과: ${title ?: "시간 초과"}")
}
