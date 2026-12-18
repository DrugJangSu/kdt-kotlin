package com.kdt.kotlin.lesson07

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

suspend fun greeting(): String {
    delay(300L) // 기다리는 동안 이 코루틴의 실행을 잠시 중단한다.
    return "참고글 준비 완료"
}

// 콘솔 main에서 코루틴을 시작할 범위를 만들고 완료까지 대기한다.
fun main() = runBlocking {
    println("1. 호출자 시작")
    // 자식 작업을 시작하고 완료나 취소를 확인할 Job을 받는다.
    val job = launch {
        println("3. ${greeting()}")
    }
    println("2. 자식 작업 요청")
    job.join() // 자식 작업이 끝날 때까지 현재 코루틴이 기다린다.
    println("4. 호출자 종료")
}