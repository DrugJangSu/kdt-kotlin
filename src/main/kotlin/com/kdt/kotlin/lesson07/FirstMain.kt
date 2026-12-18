// 이 파일이 속한 폴더(패키지) 이름. 주소 같은 역할이다.
package com.kdt.kotlin.lesson07

// 코루틴 라이브러리에서 쓸 도구를 가져온다.
import kotlinx.coroutines.delay      // 스레드를 막지 않고 잠깐 쉬는 함수
import kotlinx.coroutines.launch     // 새 코루틴(작업)을 시작하는 함수
import kotlinx.coroutines.runBlocking // 일반 코드에서 코루틴 세계로 들어가는 입구

// suspend: "중간에 멈췄다가 나중에 이어서 실행될 수 있는 함수"라는 표시.
// delay 같은 suspend 함수는 suspend 함수나 코루틴 안에서만 부를 수 있다.
suspend fun greeting(): String {
    delay(300L) // 기다리는 동안 이 코루틴의 실행을 잠시 중단한다. (300L = 0.3초, L은 Long 타입 표시)
    return "참고글 준비 완료" // 0.3초 뒤에 이 문자열을 돌려준다.
}

// 콘솔 main에서 코루틴을 시작할 범위를 만들고 완료까지 대기한다.
// runBlocking은 안의 작업이 모두 끝날 때까지 main 함수를 끝내지 않고 붙잡아 둔다.
// (이게 없으면 코루틴이 일하기도 전에 프로그램이 종료될 수 있다.)
fun main() = runBlocking {
    println("1. 호출자 시작") // 가장 먼저 실행된다.

    // 자식 작업을 시작하고 완료나 취소를 확인할 Job을 받는다.
    // launch는 작업을 "예약"만 하고 바로 다음 줄로 넘어간다. (기다리지 않는다)
    val job = launch {
        // greeting()에서 0.3초 쉬었다가 결과가 나오면 출력한다.
        // ${ } 는 문자열 안에 값을 끼워 넣는 문법이다.
        println("3. ${greeting()}")
    }

    // launch가 기다려 주지 않으므로 이 줄이 "3."보다 먼저 출력된다.
    // 그래서 출력 순서가 1 → 2 → 3 → 4 가 된다.
    println("2. 자식 작업 요청")

    job.join() // 자식 작업이 끝날 때까지 현재 코루틴이 기다린다. (스레드를 막지 않고 멈춰 있는다)

    // join이 끝나야 여기로 오므로 항상 "3." 다음에 출력된다.
    println("4. 호출자 종료")
}
